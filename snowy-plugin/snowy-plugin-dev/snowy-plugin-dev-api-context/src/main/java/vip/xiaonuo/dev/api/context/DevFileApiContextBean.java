package vip.xiaonuo.dev.api.context;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import feign.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevFileApi;
import vip.xiaonuo.dev.api.enums.DevFileCleanupResultEnum;
import vip.xiaonuo.dev.feign.DevFileFeign;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;

/**
 * 文件API上下文Bean
 *
 * @author yubaoshan
 * @date 2025/8/6 21:18
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class DevFileApiContextBean implements DevFileApi {

    final private DevFileFeign devFileFeign;

    @Override
    public String uploadDynamicReturnId(MultipartFile file) {
        return this.devFileFeign.uploadDynamicReturnId(file);
    }

    @Override
    public String uploadDynamicReturnUrl(MultipartFile file) {
        return this.devFileFeign.uploadDynamicReturnUrl(file);
    }

    @Override
    public String storageFileWithReturnUrlLocal(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlLocal(file);
    }

    @Override
    public String storageFileWithReturnIdLocal(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdLocal(file);
    }

    @Override
    public String storageFileWithReturnUrlAliyun(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlAliyun(file);
    }

    @Override
    public String storageFileWithReturnIdAliyun(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdAliyun(file);
    }

    @Override
    public String storageFileWithReturnUrlTencent(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlTencent(file);
    }

    @Override
    public String storageFileWithReturnIdTencent(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdTencent(file);
    }

    @Override
    public String storageFileWithReturnUrlMinio(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlMinio(file);
    }

    @Override
    public String storageFileWithReturnIdMinio(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdMinio(file);
    }

    @Override
    public String storageFileWithReturnUrlFtp(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlFtp(file);
    }

    @Override
    public String storageFileWithReturnIdFtp(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdFtp(file);
    }

    @Override
    public JSONObject getFileInfoById(String id) {
        return this.devFileFeign.getFileInfoById(id);
    }

    @Override
    public void deleteAbsoluteById(String id) {
        this.devFileFeign.deleteAbsoluteById(id);
    }

    @Override
    public JSONArray getFileListByIds(List<String> ids) {
        return this.devFileFeign.getFileListByIds(ids);
    }

    @Override
    public String storageFileWithReturnUrlOss(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlOss(file);
    }

    @Override
    public byte[] getFileBytes(String engine, String bucket, String fileKey) {
        return this.devFileFeign.getFileBytes(engine, bucket, fileKey);
    }

    @Override
    public String storageFileWithReturnUrlRustfs(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnUrlRustfs(file);
    }

    @Override
    public String storageFileWithReturnIdRustfs(MultipartFile file) {
        return this.devFileFeign.storageFileWithReturnIdRustfs(file);
    }

    @Override
    public Long getFileSize(String engine, String bucket, String fileKey) {
        return this.devFileFeign.getFileSize(engine, bucket, fileKey);
    }

    @Override
    public void writeFileToStream(String engine, String bucket, String fileKey, OutputStream outputStream) {
        // 原始响应不经错误解码器，需自行判断状态并关闭响应
        try (Response response = this.devFileFeign.writeFileToStream(engine, bucket, fileKey)) {
            if (response.status() != HttpStatus.OK.value()) {
                String body = ObjectUtil.isNull(response.body()) ? null : IoUtil.readUtf8(response.body().asInputStream());
                String msg = JSONUtil.isTypeJSONObject(body) ? JSONUtil.parseObj(body).getStr("msg") : body;
                throw new CommonException("读取远程文件流失败：{}", ObjectUtil.defaultIfBlank(msg, String.valueOf(response.status())));
            }
            if (ObjectUtil.isNotNull(response.body())) {
                IoUtil.copy(response.body().asInputStream(), outputStream);
            }
        } catch (IOException e) {
            throw new CommonException("读取远程文件流失败：{}", e.getMessage());
        }
    }

    @Override
    public String registerExistingFileReturnId(String engine, String bucket, String objectKey, String fileName, Long sizeBytes) {
        return this.devFileFeign.registerExistingFileReturnId(engine, bucket, objectKey, fileName, sizeBytes);
    }

    @Override
    public String storageStreamReturnId(String engine, InputStream inputStream, String fileName, Long size) {
        // Feign请求体需整体发送，跨服务时会把流读入内存，读取后关闭流与本地实现口径一致
        byte[] content = ObjectUtil.isNull(inputStream) ? null : IoUtil.readBytes(inputStream, true);
        return this.devFileFeign.storageStreamReturnId(engine, fileName, size, content);
    }

    @Override
    public void generateThumbnail(String fileId) {
        this.devFileFeign.generateThumbnail(fileId);
    }

    @Override
    public String registerSharedFileReturnId(String sourceFileId, String targetEngine, String fileName, Long sizeBytes) {
        return this.devFileFeign.registerSharedFileReturnId(sourceFileId, targetEngine, fileName, sizeBytes);
    }

    @Override
    public boolean isFileEncrypted(String fileId) {
        return this.devFileFeign.isFileEncrypted(fileId);
    }

    @Override
    public byte[] readFileHead(String engine, String bucket, String fileKey, int maxBytes) {
        return this.devFileFeign.readFileHead(engine, bucket, fileKey, maxBytes);
    }

    @Override
    public void generateThumbnail(String fileId, String imageFormat) {
        this.devFileFeign.generateThumbnailWithFormat(fileId, imageFormat);
    }

    @Override
    public JSONObject initMultipartUpload(String engine, String fileName) {
        return this.devFileFeign.initMultipartUpload(engine, fileName);
    }

    @Override
    public String uploadMultipartPart(String engine, String bucket, String fileKey, String uploadId, int partNumber,
                                      InputStream inputStream, long size) {
        // Feign请求体需整体发送，跨服务时会把分片读入内存；读取后不关闭输入流，与本地实现口径一致
        byte[] content = ObjectUtil.isNull(inputStream) ? null : IoUtil.readBytes(inputStream, false);
        return this.devFileFeign.uploadMultipartPart(engine, bucket, fileKey, uploadId, partNumber, size, content);
    }

    @Override
    public String completeMultipartUploadReturnId(String engine, String bucket, String fileKey, String uploadId,
                                                  int partTotal, String fileName, Long sizeBytes) {
        return this.devFileFeign.completeMultipartUploadReturnId(engine, bucket, fileKey, uploadId, partTotal, fileName, sizeBytes);
    }

    @Override
    public void abortMultipartUpload(String engine, String bucket, String fileKey, String uploadId) {
        this.devFileFeign.abortMultipartUpload(engine, bucket, fileKey, uploadId);
    }

    @Override
    public JSONObject getObjectLockInfo(String engine, String bucket) {
        return this.devFileFeign.getObjectLockInfo(engine, bucket);
    }

    @Override
    public int setObjectLegalHold(String engine, String bucket, String fileKey, boolean on) {
        return this.devFileFeign.setObjectLegalHold(engine, bucket, fileKey, on);
    }

    @Override
    public int setObjectRetention(String engine, String bucket, String fileKey, Date retainUntil) {
        return this.devFileFeign.setObjectRetention(engine, bucket, fileKey,
                ObjectUtil.isNull(retainUntil) ? null : DateUtil.formatDateTime(retainUntil));
    }

    @Override
    public int deleteAbsoluteAllVersionsById(String id, boolean bypassGovernance) {
        return this.devFileFeign.deleteAbsoluteAllVersionsById(id, bypassGovernance);
    }

    @Override
    public JSONObject getFileInfoByIdIncludeDeleted(String id) {
        return this.devFileFeign.getFileInfoByIdIncludeDeleted(id);
    }

    @Override
    public void storageRustFsFile(String bucket, String key, byte[] bytes) {
        this.devFileFeign.storageRustFsFile(bucket, key, bytes);
    }

    @Override
    public int deleteRustFsByPrefix(String bucket, String prefix) {
        return this.devFileFeign.deleteRustFsByPrefix(bucket, prefix);
    }

    @Override
    public String prepareDynamicUpload(String fileName, Long size, String ownerId) {
        return this.prepareDynamicUpload(fileName, size, ownerId, true);
    }

    @Override
    public String prepareDynamicUpload(String fileName, Long size, String ownerId, boolean isDownloadAuth) {
        requireTransaction();
        String fileId = this.devFileFeign.prepareDynamicUpload(fileName, size, ownerId, isDownloadAuth);
        registerRollback(fileId, false);
        return fileId;
    }

    @Override
    public boolean isFileOwnedBy(String fileId, String ownerId) {
        return this.devFileFeign.isFileOwnedBy(fileId, ownerId);
    }

    @Override
    public void writePreparedUpload(String fileId, MultipartFile file) {
        requireTransaction();
        this.devFileFeign.writePreparedUpload(fileId, file);
        registerRollback(fileId, true);
    }

    @Override
    public void writePreparedDerivedUpload(String fileId, MultipartFile file, String parentFileId) {
        requireTransaction();
        this.devFileFeign.writePreparedDerivedUpload(fileId, file, parentFileId);
        registerRollback(fileId, true);
    }

    @Override
    public String cleanupPreparedUpload(String fileId) {
        return this.devFileFeign.cleanupPreparedUpload(fileId);
    }

    /**
     * 校验当前存在业务事务，与单体版的调用约束保持一致
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    private void requireTransaction() {
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            throw new CommonException("预留文件的登记和写入须在业务事务内调用");
        }
    }

    /**
     * 业务事务回滚时，回收远程服务已提交的预留文件
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    private void registerRollback(String fileId, boolean isWritten) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCompletion(int status) {
                if (status != STATUS_ROLLED_BACK) {
                    return;
                }
                try {
                    String result = devFileFeign.cleanupPreparedUpload(fileId);
                    // 本事务写入的文件已在远程服务标记就绪，回收接口会保留，需直接删除
                    if (isWritten && DevFileCleanupResultEnum.RETAINED.getValue().equals(result)) {
                        devFileFeign.deleteAbsoluteById(fileId);
                    }
                } catch (Exception e) {
                    log.error(">>> 业务回滚后回收预留文件失败，文件id：{}", fileId, e);
                }
            }
        });
    }
}
