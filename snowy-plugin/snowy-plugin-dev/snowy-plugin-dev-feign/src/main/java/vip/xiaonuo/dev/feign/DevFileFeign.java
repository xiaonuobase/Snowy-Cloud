/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.dev.feign;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import feign.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.consts.FeignConstant;

import java.util.List;

/**
 * 文件API接口 Feign
 *
 * @author dongxiayu
 * @date 2022/11/22 22:46
 */
@FeignClient(name= FeignConstant.WEB_APP, contextId = "DevFileFeign")
public interface DevFileFeign {

    /**
     * 动态上传文件返回id（使用系统配置的默认文件引擎）
     *
     * @author xuyuxiang
     * @date 2021/10/13 14:01
     **/
    @PostMapping(value = "/feign/dev/file/uploadDynamicReturnId", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String uploadDynamicReturnId(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 动态上传文件返回url（使用系统配置的默认文件引擎）
     *
     * @author xuyuxiang
     * @date 2021/10/13 14:01
     **/
    @PostMapping(value = "/feign/dev/file/uploadDynamicReturnUrl", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String uploadDynamicReturnUrl(@RequestPart(value = "file",required = false) MultipartFile file);

    /* =========本地文件========= */

    /**
     * 上传文件返回Url
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlLocal", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlLocal(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdLocal", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdLocal(@RequestPart(value = "file",required = false) MultipartFile file);

    /* =========阿里云文件========= */

    /**
     * 上传文件返回Url
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlAliyun", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlAliyun(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdAliyun", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdAliyun(@RequestPart(value = "file",required = false) MultipartFile file);

    /* =========腾讯云件========= */

    /**
     * 上传文件返回Url
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlTencent", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlTencent(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdTencent", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdTencent(@RequestPart(value = "file",required = false) MultipartFile file);

    /* =========MINIO件========= */

    /**
     * 上传文件返回Url
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlMinio", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlMinio(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlFtp", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlFtp(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdFtp", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdFtp(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 上传文件返回Id
     *
     * @param file 文件
     * @author xuyuxiang
     * @date 2022/6/22 17:44
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdMinio", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdMinio(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 通过文件id查询文件详情
     *
     * @author chengchuanyao
     * @date 2024/7/26 16:10
     */
    @PostMapping("/feign/dev/file/getFileInfoById")
    JSONObject getFileInfoById(@RequestParam(value = "id",required = false) String id);


    /**
     * 根据文件id物理删除文件
     *
     * @author xuyuxiang
     * @date 2022/8/4 10:36
     **/
    @PostMapping("/feign/dev/file/deleteAbsoluteById")
    void deleteAbsoluteById(@RequestParam(value = "id",required = false) String id);

    /**
     * 根据文件id物理删除文件
     *
     * @author xuyuxiang
     * @date 2022/8/4 10:36
     **/
    @PostMapping("/feign/dev/file/getFileListByIds")
    JSONArray getFileListByIds(@RequestParam(value = "ids") List<String> ids);

    /**
     * 根据配置的存储类型，返回不同的URL
     *
     * @author yubaoshan
     * @date 2025/8/6 21:18
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlOss", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlOss(@RequestPart(value = "file") MultipartFile file);

    /**
     * 根据配置的存储类型，返回不同的URL
     *
     * @author yubaoshan
     * @date 2025/8/6 21:18
     **/
    @PostMapping("/feign/dev/file/getFileBytes")
    byte[] getFileBytes(@RequestParam(value = "engine") String engine,
                                       @RequestParam(value = "bucket") String bucket, @RequestParam(value = "fileKey") String fileKey);

    /* =========RUSTFS文件========= */

    /**
     * RUSTFS上传文件返回Url
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnUrlRustfs", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnUrlRustfs(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * RUSTFS上传文件返回Id
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping(value = "/feign/dev/file/storageFileWithReturnIdRustfs", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String storageFileWithReturnIdRustfs(@RequestPart(value = "file",required = false) MultipartFile file);

    /**
     * 根据存储引擎、桶名和文件键读取文件实际字节数，文件不存在返回null
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/getFileSize")
    Long getFileSize(@RequestParam(value = "engine", required = false) String engine,
                     @RequestParam(value = "bucket", required = false) String bucket,
                     @RequestParam(value = "fileKey", required = false) String fileKey);

    /**
     * 根据存储引擎、桶名和文件键读取文件流（返回原始响应，由调用方边读边写，不整读进内存）
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/writeFileToStream")
    Response writeFileToStream(@RequestParam(value = "engine", required = false) String engine,
                               @RequestParam(value = "bucket", required = false) String bucket,
                               @RequestParam(value = "fileKey", required = false) String fileKey);

    /**
     * 登记对象存储中已存在的对象为底座文件，返回文件id
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/registerExistingFileReturnId")
    String registerExistingFileReturnId(@RequestParam(value = "engine", required = false) String engine,
                                        @RequestParam(value = "bucket", required = false) String bucket,
                                        @RequestParam(value = "objectKey", required = false) String objectKey,
                                        @RequestParam(value = "fileName", required = false) String fileName,
                                        @RequestParam(value = "sizeBytes", required = false) Long sizeBytes);

    /**
     * 按字节内容存储文件（Feign请求体只能整体发送），返回文件id
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/storageStreamReturnId")
    String storageStreamReturnId(@RequestParam(value = "engine", required = false) String engine,
                                 @RequestParam(value = "fileName", required = false) String fileName,
                                 @RequestParam(value = "size", required = false) Long size,
                                 @RequestBody(required = false) byte[] content);

    /**
     * 为没有缩略图的图片底座文件补生成缩略图
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/generateThumbnail")
    void generateThumbnail(@RequestParam(value = "fileId", required = false) String fileId);

    /**
     * 按内容复用已有存储对象登记一条新的底座文件记录，返回文件id
     *
     * @author yubaoshan
     * @date 2026/10/16 10:00
     **/
    @PostMapping("/feign/dev/file/registerSharedFileReturnId")
    String registerSharedFileReturnId(@RequestParam(value = "sourceFileId", required = false) String sourceFileId,
                                      @RequestParam(value = "targetEngine", required = false) String targetEngine,
                                      @RequestParam(value = "fileName", required = false) String fileName,
                                      @RequestParam(value = "sizeBytes", required = false) Long sizeBytes);

    /**
     * 查询底座文件的存储对象是否已在服务端加密
     *
     * @author yubaoshan
     * @date 2026/10/25 10:00
     **/
    @PostMapping("/feign/dev/file/isFileEncrypted")
    boolean isFileEncrypted(@RequestParam(value = "fileId", required = false) String fileId);

    /**
     * 读取文件开头最多maxBytes个字节
     *
     * @author yubaoshan
     * @date 2026/10/25 16:00
     **/
    @PostMapping("/feign/dev/file/readFileHead")
    byte[] readFileHead(@RequestParam(value = "engine", required = false) String engine,
                        @RequestParam(value = "bucket", required = false) String bucket,
                        @RequestParam(value = "fileKey", required = false) String fileKey,
                        @RequestParam(value = "maxBytes") int maxBytes);

    /**
     * 按指定图片格式补生成缩略图
     *
     * @author yubaoshan
     * @date 2026/10/25 16:00
     **/
    @PostMapping("/feign/dev/file/generateThumbnailWithFormat")
    void generateThumbnailWithFormat(@RequestParam(value = "fileId", required = false) String fileId,
                                     @RequestParam(value = "imageFormat", required = false) String imageFormat);

    /**
     * 发起原生分片上传
     *
     * @author yubaoshan
     * @date 2026/10/25 20:00
     **/
    @PostMapping("/feign/dev/file/initMultipartUpload")
    JSONObject initMultipartUpload(@RequestParam(value = "engine", required = false) String engine,
                                   @RequestParam(value = "fileName", required = false) String fileName);

    /**
     * 上传一个原生分片，请求体为分片字节
     *
     * @author yubaoshan
     * @date 2026/10/25 20:00
     **/
    @PostMapping("/feign/dev/file/uploadMultipartPart")
    String uploadMultipartPart(@RequestParam(value = "engine", required = false) String engine,
                               @RequestParam(value = "bucket", required = false) String bucket,
                               @RequestParam(value = "fileKey", required = false) String fileKey,
                               @RequestParam(value = "uploadId", required = false) String uploadId,
                               @RequestParam(value = "partNumber") int partNumber,
                               @RequestParam(value = "size") long size,
                               @RequestBody(required = false) byte[] content);

    /**
     * 合并原生分片并登记为底座文件
     *
     * @author yubaoshan
     * @date 2026/10/25 20:00
     **/
    @PostMapping("/feign/dev/file/completeMultipartUploadReturnId")
    String completeMultipartUploadReturnId(@RequestParam(value = "engine", required = false) String engine,
                                           @RequestParam(value = "bucket", required = false) String bucket,
                                           @RequestParam(value = "fileKey", required = false) String fileKey,
                                           @RequestParam(value = "uploadId", required = false) String uploadId,
                                           @RequestParam(value = "partTotal") int partTotal,
                                           @RequestParam(value = "fileName", required = false) String fileName,
                                           @RequestParam(value = "sizeBytes", required = false) Long sizeBytes);

    /**
     * 中止原生分片上传
     *
     * @author yubaoshan
     * @date 2026/10/25 20:00
     **/
    @PostMapping("/feign/dev/file/abortMultipartUpload")
    void abortMultipartUpload(@RequestParam(value = "engine", required = false) String engine,
                              @RequestParam(value = "bucket", required = false) String bucket,
                              @RequestParam(value = "fileKey", required = false) String fileKey,
                              @RequestParam(value = "uploadId", required = false) String uploadId);

    /**
     * 查询存储桶的对象锁与版本控制
     *
     * @author yubaoshan
     * @date 2026/10/25 22:00
     **/
    @PostMapping("/feign/dev/file/getObjectLockInfo")
    JSONObject getObjectLockInfo(@RequestParam(value = "engine", required = false) String engine,
                                 @RequestParam(value = "bucket", required = false) String bucket);

    /**
     * 给存储对象全部版本设置或解除法律保留
     *
     * @author yubaoshan
     * @date 2026/10/25 22:00
     **/
    @PostMapping("/feign/dev/file/setObjectLegalHold")
    int setObjectLegalHold(@RequestParam(value = "engine", required = false) String engine,
                           @RequestParam(value = "bucket", required = false) String bucket,
                           @RequestParam(value = "fileKey", required = false) String fileKey,
                           @RequestParam(value = "on") boolean on);

    /**
     * 设置存储对象全部版本的保留期，时间格式 yyyy-MM-dd HH:mm:ss
     *
     * @author yubaoshan
     * @date 2026/10/25 22:00
     **/
    @PostMapping("/feign/dev/file/setObjectRetention")
    int setObjectRetention(@RequestParam(value = "engine", required = false) String engine,
                           @RequestParam(value = "bucket", required = false) String bucket,
                           @RequestParam(value = "fileKey", required = false) String fileKey,
                           @RequestParam(value = "retainUntil", required = false) String retainUntil);

    /**
     * 物理删除底座文件并删除存储对象的全部版本
     *
     * @author yubaoshan
     * @date 2026/10/25 22:00
     **/
    @PostMapping("/feign/dev/file/deleteAbsoluteAllVersionsById")
    int deleteAbsoluteAllVersionsById(@RequestParam(value = "id") String id,
                                      @RequestParam(value = "bypassGovernance") boolean bypassGovernance);

    /**
     * 查询文件详情（含已逻辑删除的）
     *
     * @author yubaoshan
     * @date 2026/10/26 14:00
     **/
    @PostMapping("/feign/dev/file/getFileInfoByIdIncludeDeleted")
    JSONObject getFileInfoByIdIncludeDeleted(@RequestParam(value = "id", required = false) String id);

    /**
     * 把字节写入RUSTFS指定桶和键
     *
     * @author yubaoshan
     * @date 2026/12/02 21:00
     **/
    @PostMapping("/feign/dev/file/storageRustFsFile")
    void storageRustFsFile(@RequestParam(value = "bucket", required = false) String bucket,
                           @RequestParam(value = "key", required = false) String key,
                           @RequestBody(required = false) byte[] bytes);

    /**
     * 按前缀删除RUSTFS对象
     *
     * @author yubaoshan
     * @date 2026/12/02 21:00
     **/
    @PostMapping("/feign/dev/file/deleteRustFsByPrefix")
    int deleteRustFsByPrefix(@RequestParam(value = "bucket", required = false) String bucket,
                             @RequestParam(value = "prefix", required = false) String prefix);

    /**
     * 预留上传文件并指定是否鉴权下载
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    @PostMapping("/feign/dev/file/prepareDynamicUpload")
    String prepareDynamicUpload(@RequestParam(value = "fileName", required = false) String fileName,
                                @RequestParam(value = "size", required = false) Long size,
                                @RequestParam(value = "ownerId", required = false) String ownerId,
                                @RequestParam(value = "isDownloadAuth", required = false) boolean isDownloadAuth);

    /**
     * 校验文件是否属于指定用户
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    @PostMapping("/feign/dev/file/isFileOwnedBy")
    boolean isFileOwnedBy(@RequestParam(value = "fileId", required = false) String fileId,
                          @RequestParam(value = "ownerId", required = false) String ownerId);

    /**
     * 写入预留文件
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    @PostMapping(value = "/feign/dev/file/writePreparedUpload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    void writePreparedUpload(@RequestParam(value = "fileId", required = false) String fileId,
                             @RequestPart(value = "file", required = false) MultipartFile file);

    /**
     * 写入预留文件并绑定为原文件的派生文件
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    @PostMapping(value = "/feign/dev/file/writePreparedDerivedUpload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    void writePreparedDerivedUpload(@RequestParam(value = "fileId", required = false) String fileId,
                                    @RequestPart(value = "file", required = false) MultipartFile file,
                                    @RequestParam(value = "parentFileId", required = false) String parentFileId);

    /**
     * 回收未提交的预留文件，返回等待、保留或已删除状态
     *
     * @author xuyuxiang
     * @date 2026/12/23 10:00
     */
    @PostMapping("/feign/dev/file/cleanupPreparedUpload")
    String cleanupPreparedUpload(@RequestParam(value = "fileId", required = false) String fileId);
}
