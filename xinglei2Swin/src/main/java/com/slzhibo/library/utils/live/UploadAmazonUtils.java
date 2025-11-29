package com.slzhibo.library.utils.live;

import android.content.Context;
import android.text.TextUtils;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.amazonaws.regions.Region;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.fourthline.cling.support.model.dlna.DLNAProfiles.DLNAMimeTypes;

public class UploadAmazonUtils {
    String accessKey;
    String endPoint;
    private Context mContext;
    private Map<Integer, TransferObserver> observerMap = new HashMap();
    String secretKey;
    private TransferUtility transferUtility;
    private UpdateKeyListener updateKeyListener;
    private Map<Integer, HJProductContentEntity> uploadS3Map = new HashMap();

    public interface UpdateKeyListener {
        void updateFail(HJProductContentEntity hJProductContentEntity);
    }

    public UploadAmazonUtils(Context context) {
        this.mContext = context;
    }

    public void beginUpload(File file, HJProductContentEntity hJProductContentEntity, TransferListener transferListener) {
        if (file != null) {
            if (file.exists()) {
                String string = SPUtils.getInstance().getString(ConstantUtils.S3_KEY_EXPIRE);
                if (System.currentTimeMillis() - Long.valueOf(SPUtils.getInstance().getLong(ConstantUtils.S3_KEY_START_TIME)).longValue() > NumberUtils.string2long(string)) {
                    requestKey(file, hJProductContentEntity, transferListener);
                    return;
                } else {
                    transferUtilityUpload(file, hJProductContentEntity, transferListener);
                    return;
                }
            }
        }
        hJProductContentEntity.uploadStatus = 8;
        ToastUtils.showShort(this.mContext.getString(R.string.fq_hj_no_file));
    }

    public void requestKey(File file, HJProductContentEntity hJProductContentEntity, TransferListener transferListener) {
        final File file2 = file;
        final HJProductContentEntity hJProductContentEntity2 = hJProductContentEntity;
        final TransferListener transferListener2 = transferListener;
        ApiRetrofit.getInstance().getApiService().productKeyService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJProductKeyEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductKeyEntity>(this.mContext, false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(HJProductKeyEntity hJProductKeyEntity) {
                UploadAmazonUtils.this.initTransferUtility(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
                SPUtils.getInstance().put(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
                SPUtils.getInstance().put(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
                UploadAmazonUtils.this.transferUtilityUpload(file2, hJProductContentEntity2, transferListener2);
            }

            public void onError(int i, String str) {
                if (UploadAmazonUtils.this.updateKeyListener != 0) {
                    UploadAmazonUtils.this.updateKeyListener.updateFail(hJProductContentEntity2);
                }
            }
        });
    }

    private void transferUtilityUpload(File file, HJProductContentEntity hJProductContentEntity, TransferListener transferListener) {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(getFileContentType(file.getName()));
        file = this.transferUtility.upload(hJProductContentEntity.bucket, hJProductContentEntity.objectKey, file, objectMetadata, CannedAccessControlList.PublicRead);
        hJProductContentEntity.s3TaskId = file.getId();
        this.uploadS3Map.put(Integer.valueOf(file.getId()), hJProductContentEntity);
        this.observerMap.put(Integer.valueOf(file.getId()), file);
        file.setTransferListener(transferListener);
    }

    public void setUpdateKeyListener(UpdateKeyListener updateKeyListener) {
        this.updateKeyListener = updateKeyListener;
    }

    public HJProductContentEntity getEntityById(int i) {
        return (HJProductContentEntity) this.uploadS3Map.get(Integer.valueOf(i));
    }

    public void initTransferUtility(String str, String str2, String str3) {
        this.accessKey = str;
        this.secretKey = str2;
        this.endPoint = str3;
        AWSCredentials basicAWSCredentials = new BasicAWSCredentials(str, str2);
        str = Region.getRegion("us-east-1");
        str2 = new ClientConfiguration();
        str2.setMaxErrorRetry(3);
        str2.setConnectionTimeout(60000);
        str2.setSocketTimeout(60000);
        str2.setProtocol(Protocol.HTTP);
        str2.setMaxConnections(50);
        AmazonS3 amazonS3Client = new AmazonS3Client(basicAWSCredentials, str, str2);
        str = S3ClientOptions.builder().setPathStyleAccess(true).build();
        amazonS3Client.setEndpoint(str3);
        amazonS3Client.setS3ClientOptions(str);
        this.transferUtility = TransferUtility.builder().context(this.mContext.getApplicationContext()).s3Client(amazonS3Client).build();
    }

    public String getFileContentType(String str) {
        String str2 = "image/jpeg";
        if (TextUtils.isEmpty(str) || str.endsWith(".jpg")) {
            return str2;
        }
        if (str.endsWith(".png")) {
            return "image/png";
        }
        if (str.endsWith(".mp4")) {
            return "video/mp4";
        }
        if (str.endsWith(".3gp")) {
            return "video/3gp";
        }
        if (str.endsWith(".mpg")) {
            return "video/mpeg";
        }
        if (str.endsWith(".avi")) {
            return "video/avi";
        }
        if (str.endsWith(".mov")) {
            return "video/mov";
        }
        return str.endsWith(".mkv") != null ? DLNAMimeTypes.MIME_VIDEO_MATROSKA : str2;
    }

    public void pauseTask(int i) {
        if (i != -1) {
            this.transferUtility.pause(i);
        }
    }

    public void resumeTask(int i, TransferListener transferListener) {
        if (i != -1) {
            this.transferUtility.resume(i);
            ((TransferObserver) this.observerMap.get(Integer.valueOf(i))).setTransferListener(transferListener);
        }
    }

    public void delTask(int i) {
        if (i != -1) {
            this.transferUtility.deleteTransferRecord(i);
            this.observerMap.remove(Integer.valueOf(i));
            this.uploadS3Map.remove(Integer.valueOf(i));
        }
    }

    public void delAll() {
        for (TransferObserver id : this.observerMap.values()) {
            this.transferUtility.deleteTransferRecord(id.getId());
        }
        this.observerMap.clear();
        this.uploadS3Map.clear();
    }
}
