package com.one.cucumber.p278c.p279a;

import android.os.Handler;
import android.os.Looper;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.services.p092s3.AmazonS3Client;
import com.amazonaws.services.p092s3.S3ClientOptions;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.PartTagBean;
import com.one.cucumber.entity.SplitFileInfo;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.p278c.p279a.C8883h;
import com.one.cucumber.p278c.p279a.RunnableC8878f;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UploadService;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10722v;
import com.success.wtsecret.base.C11999d;
import com.success.wtsecret.p335b.C11990a;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.one.cucumber.c.a.h */
/* loaded from: classes4.dex */
public class C8883h extends Thread {

    /* renamed from: a */
    private UploadService.AbstractC9924a f28852a;

    /* renamed from: b */
    private UploadInfo f28853b;

    /* renamed from: c */
    private boolean f28854c;

    /* renamed from: d */
    private AmazonS3Client f28855d;

    /* renamed from: f */
    private List<PartTagBean> f28857f;

    /* renamed from: g */
    private String f28858g;

    /* renamed from: h */
    private String f28859h;

    /* renamed from: e */
    private String f28856e = C10633an.m36595a().m36561i().getParamList().getBucketName();

    /* renamed from: i */
    private Handler f28860i = new Handler(Looper.getMainLooper());

    public C8883h(UploadInfo uploadInfo, UploadService.AbstractC9924a aVar) {
        this.f28853b = uploadInfo;
        this.f28852a = aVar;
        this.f28857f = new ArrayList();
        if (C11999d.m31839a(this.f28853b.getPathKey())) {
            String str = this.f28853b.getHash() + UUID.randomUUID();
            this.f28859h = "android/" + C11990a.m31857a(str) + this.f28853b.getSuffix();
            this.f28853b.setPathKey(this.f28859h);
        } else {
            this.f28859h = this.f28853b.getPathKey();
        }
        C10722v.m36055a("准备上传：" + this.f28859h);
        if (!C11999d.m31839a(this.f28853b.getUploadId())) {
            this.f28858g = this.f28853b.getUploadId();
            C10722v.m36055a("继续上传：uploadID = " + this.f28858g);
        }
        List<PartTagBean> partETags = this.f28853b.getPartETags();
        if (partETags != null) {
            this.f28857f = partETags;
            String str2 = "\n";
            for (PartTagBean partTagBean : partETags) {
                str2 = partTagBean.getETag() + " - " + partTagBean.getPartNumber() + "\n";
            }
            C10722v.m36055a("已经上传的分片：" + str2);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        m41437c();
    }

    /* renamed from: a */
    public void m41454a(int i) {
        this.f28852a.mo38756a(this.f28853b, i);
        this.f28854c = true;
    }

    /* renamed from: a */
    public void m41455a() {
        this.f28854c = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m41442b() {
        return this.f28854c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m41437c() {
        if (!m41442b()) {
            SplitFileInfo splitFileInfo = this.f28853b.getSplitFileInfo();
            if (splitFileInfo == null) {
                this.f28852a.mo38754a(this.f28853b, new NullPointerException("视频文件丢失"));
                return;
            }
            SplitFileInfo.Block nextBlockWithoutUploadPath = this.f28853b.getSplitFileInfo().getNextBlockWithoutUploadPath();
            this.f28852a.mo38755a(this.f28853b, nextBlockWithoutUploadPath);
            C8866a.m41471a().execute(new RunnableC8878f(new C88841(splitFileInfo, nextBlockWithoutUploadPath)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.c.a.h$1 */
    /* loaded from: classes4.dex */
    public class C88841 implements RunnableC8878f.AbstractC8881a {

        /* renamed from: a */
        final /* synthetic */ SplitFileInfo f28861a;

        /* renamed from: b */
        final /* synthetic */ SplitFileInfo.Block f28862b;

        C88841(SplitFileInfo splitFileInfo, SplitFileInfo.Block block) {
            this.f28861a = splitFileInfo;
            this.f28862b = block;
        }

        @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
        /* renamed from: a */
        public void mo41420a(String str, String str2) {
            if (!C8883h.this.m41442b()) {
                final AmazonS3Client a = C8883h.this.m41443a(str, str2);
                if (!this.f28861a.isBlock()) {
                    C8883h.this.m41453a(a);
                    return;
                }
                C8866a a2 = C8866a.m41471a();
                final SplitFileInfo.Block block = this.f28862b;
                a2.execute(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$d44P3XHW4OHZ9tp_fofbXp1qDHo
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8883h.C88841.this.m41426a(block, a);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41426a(final SplitFileInfo.Block block, final AmazonS3Client amazonS3Client) {
            if (block != null) {
                try {
                    C10722v.m36055a("准备连接s3");
                    if (C11999d.m31839a(C8883h.this.f28858g)) {
                        InitiateMultipartUploadRequest initiateMultipartUploadRequest = new InitiateMultipartUploadRequest(C8883h.this.f28856e, C8883h.this.f28859h);
                        initiateMultipartUploadRequest.setCannedACL(CannedAccessControlList.PublicRead);
                        C8883h.this.f28858g = amazonS3Client.mo63277a(initiateMultipartUploadRequest).m62877c();
                        C8883h.this.f28853b.setUploadId(C8883h.this.f28858g);
                    }
                    FileInputStream fileInputStream = new FileInputStream(new File(block.getBlockPath()));
                    ObjectMetadata objectMetadata = new ObjectMetadata();
                    objectMetadata.setContentLength(block.getSize());
                    final AtomicLong atomicLong = new AtomicLong();
                    C10722v.m36055a("----------------------------------------------\n开始上传\n上传id = " + C8883h.this.f28858g + "\n分片号码 = " + (block.getIndex() + 1) + "\npathKey = " + C8883h.this.f28859h + "\n----------------------------------------------");
                    PartETag c = amazonS3Client.mo63275a((UploadPartRequest) new UploadPartRequest().withBucketName(C8883h.this.f28856e).withKey(C8883h.this.f28859h).withUploadId(C8883h.this.f28858g).withInputStream(fileInputStream).withPartSize(block.getSize()).withPartNumber(block.getIndex() + 1).withObjectMetadata(objectMetadata).withGeneralProgressListener(new ProgressListener() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$kUYMVHSPVLsa0-BXN2JCC8jPdaQ
                        @Override // com.amazonaws.event.ProgressListener
                        public final void progressChanged(ProgressEvent progressEvent) {
                            C8883h.C88841.this.m41423a(atomicLong, amazonS3Client, block, progressEvent);
                        }
                    })).m62403c();
                    StringBuilder sb = new StringBuilder();
                    sb.append("分片上传完毕：");
                    sb.append(c.m62681b());
                    sb.append(" - ");
                    sb.append(c.m62684a());
                    C10722v.m36055a(sb.toString());
                    C8883h.this.f28857f.add(new PartTagBean(c.m62684a(), c.m62681b()));
                    C8883h.this.f28853b.setPartETags(C8883h.this.f28857f);
                    fileInputStream.close();
                    if (!C8883h.this.m41442b()) {
                        if (!C11999d.m31839a(c.m62681b())) {
                            ArrayList<SplitFileInfo.Block> blockPathList = C8883h.this.f28853b.getSplitFileInfo().getBlockPathList();
                            blockPathList.get(block.getIndex()).setUploadPath(C8883h.this.f28859h);
                            C8883h.this.f28853b.getSplitFileInfo().setBlockPathList(blockPathList);
                            C8883h.this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$RMQKeR7aJab_QOM8plSIMSDRPK0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8883h.C88841.this.m41427a(block);
                                }
                            });
                            if (C8883h.this.f28853b.getSplitFileInfo().getNextBlockWithoutUploadPath() != null) {
                                C8883h.this.m41437c();
                                return;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            for (PartTagBean partTagBean : C8883h.this.f28857f) {
                                sb2.append(partTagBean.getETag());
                                sb2.append(" - ");
                                sb2.append(partTagBean.getPartNumber());
                                sb2.append("\n");
                            }
                            C10722v.m36055a("开始合并，合并分片：" + ((Object) sb2));
                            Collections.sort(C8883h.this.f28857f, $$Lambda$h$1$Cm1n3e4FK7S8qt5zofjzpQKgmE.INSTANCE);
                            ArrayList arrayList = new ArrayList();
                            for (PartTagBean partTagBean2 : C8883h.this.f28857f) {
                                arrayList.add(new PartETag(partTagBean2.getPartNumber(), partTagBean2.getETag()));
                            }
                            if (!C11999d.m31839a(amazonS3Client.mo63281a(new CompleteMultipartUploadRequest(C8883h.this.f28856e, C8883h.this.f28859h, C8883h.this.f28858g, arrayList)).getETag())) {
                                SplitFileInfo splitFileInfo = C8883h.this.f28853b.getSplitFileInfo();
                                if (!C11999d.m31839a(splitFileInfo.getCoverVertical())) {
                                    C8883h.this.m41452a(amazonS3Client, splitFileInfo.getCoverVertical(), 1);
                                } else if (!C11999d.m31839a(splitFileInfo.getCoverHorizontal())) {
                                    C8883h.this.m41452a(amazonS3Client, splitFileInfo.getCoverHorizontal(), 2);
                                }
                            } else {
                                C8883h.this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$8yQZ87yH0BgfNA2zklB3y_UQ85U
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C8883h.C88841.this.m41422b();
                                    }
                                });
                            }
                        } else {
                            C8883h.this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$2-8q0O66x5y2lkVB88ZWGrZIpmY
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8883h.C88841.this.m41429a();
                                }
                            });
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    C8883h.this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$wZcRgCWYbHDx0rrEzgR7RcBJr1w
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8883h.C88841.this.m41424a(e);
                        }
                    });
                }
            } else if (C8883h.this.f28853b.getUploadType() == 23502) {
                SplitFileInfo splitFileInfo2 = C8883h.this.f28853b.getSplitFileInfo();
                if (!C11999d.m31839a(splitFileInfo2.getCoverVertical())) {
                    UploadInfo uploadInfo = C8883h.this.f28853b;
                    uploadInfo.setCoverVertical("/" + C8883h.this.f28856e + "/" + C8883h.this.f28859h);
                } else if (!C11999d.m31839a(splitFileInfo2.getCoverHorizontal())) {
                    UploadInfo uploadInfo2 = C8883h.this.f28853b;
                    uploadInfo2.setCoverHorizontal("/" + C8883h.this.f28856e + "/" + C8883h.this.f28859h);
                }
            } else {
                SplitFileInfo splitFileInfo3 = C8883h.this.f28853b.getSplitFileInfo();
                if (!C11999d.m31839a(splitFileInfo3.getCoverVertical())) {
                    C8883h.this.m41452a(amazonS3Client, splitFileInfo3.getCoverVertical(), 1);
                } else if (!C11999d.m31839a(splitFileInfo3.getCoverHorizontal())) {
                    C8883h.this.m41452a(amazonS3Client, splitFileInfo3.getCoverHorizontal(), 2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41423a(final AtomicLong atomicLong, AmazonS3Client amazonS3Client, final SplitFileInfo.Block block, ProgressEvent progressEvent) {
            atomicLong.addAndGet(progressEvent.m66039a());
            if (C8883h.this.m41442b()) {
                amazonS3Client.mo63388e();
            } else {
                C8883h.this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$1$3ZlpRh4acMdUb-rloA13JEC1anI
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8883h.C88841.this.m41425a(block, atomicLong);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41425a(SplitFileInfo.Block block, AtomicLong atomicLong) {
            C8883h.this.f28852a.mo38758a(block, block.getSize(), atomicLong.get(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41427a(SplitFileInfo.Block block) {
            C8883h.this.f28852a.mo38753b(C8883h.this.f28853b, block);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ int m41428a(PartTagBean partTagBean, PartTagBean partTagBean2) {
            return partTagBean.getPartNumber() - partTagBean2.getPartNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m41422b() {
            C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, new RuntimeException(C9025c.C9102z.C9112j.f30163l));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41429a() {
            C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, new RuntimeException(C9025c.C9102z.C9112j.f30163l));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41424a(Exception exc) {
            C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, exc);
        }

        @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
        /* renamed from: a */
        public void mo41419a(Throwable th) {
            C10722v.m36055a("密钥对获取失败", th);
            C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AmazonS3Client m41443a(String str, String str2) {
        AmazonS3Client amazonS3Client = this.f28855d;
        if (amazonS3Client != null) {
            return amazonS3Client;
        }
        StartUpCombine i = C10633an.m36595a().m36561i();
        ClientConfiguration clientConfiguration = new ClientConfiguration();
        clientConfiguration.m66371e(3);
        clientConfiguration.m66398a(10);
        clientConfiguration.m66356i(8000);
        clientConfiguration.m66363g(8000);
        this.f28855d = new AmazonS3Client(new BasicAWSCredentials(str, str2), clientConfiguration);
        this.f28855d.mo63581a(S3ClientOptions.m63375a().m63362b(true).m63365a());
        this.f28855d.mo63509a(i.getParamList().getEndpoint());
        return this.f28855d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41452a(AmazonS3Client amazonS3Client, String str, int i) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("开始上传");
        sb.append(i == 1 ? "竖屏" : "横屏");
        sb.append("封面：");
        sb.append(str);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        objArr[0] = sb.toString();
        C10722v.m36055a(objArr);
        C8866a.m41471a().execute(new RunnableC8878f(new C88852(str, amazonS3Client, i)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.c.a.h$2 */
    /* loaded from: classes4.dex */
    public class C88852 implements RunnableC8878f.AbstractC8881a {

        /* renamed from: a */
        final /* synthetic */ String f28864a;

        /* renamed from: b */
        final /* synthetic */ AmazonS3Client f28865b;

        /* renamed from: c */
        final /* synthetic */ int f28866c;

        C88852(String str, AmazonS3Client amazonS3Client, int i) {
            this.f28864a = str;
            this.f28865b = amazonS3Client;
            this.f28866c = i;
        }

        @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
        /* renamed from: a */
        public void mo41420a(String str, String str2) {
            C8866a a = C8866a.m41471a();
            final String str3 = this.f28864a;
            final AmazonS3Client amazonS3Client = this.f28865b;
            final int i = this.f28866c;
            a.execute(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$2$aAwluKqtlm3p4HdlVwhnOLSp_eM
                @Override // java.lang.Runnable
                public final void run() {
                    C8883h.C88852.this.m41421a(str3, amazonS3Client, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m41421a(String str, AmazonS3Client amazonS3Client, int i) {
            try {
                String substring = str.substring(str.lastIndexOf("."));
                StringBuilder sb = new StringBuilder();
                sb.append("android/");
                sb.append(C11990a.m31857a(str + System.currentTimeMillis()));
                sb.append(substring);
                String sb2 = sb.toString();
                File file = new File(str);
                ObjectMetadata objectMetadata = new ObjectMetadata();
                objectMetadata.setContentLength(file.length());
                PutObjectRequest putObjectRequest = new PutObjectRequest(C8883h.this.f28856e, sb2, new FileInputStream(file), objectMetadata);
                putObjectRequest.withCannedAcl(CannedAccessControlList.PublicRead);
                if (!C11999d.m31839a(amazonS3Client.mo63276a(putObjectRequest).m62621a())) {
                    if (i == 1) {
                        C8883h.this.f28853b.setCoverVertical(sb2);
                    } else if (i == 2) {
                        C8883h.this.f28853b.setCoverHorizontal(sb2);
                    }
                    C10722v.m36055a("封面上传完毕，后台保存路径：" + sb2);
                    C8883h.this.m41444a(C8883h.this.f28853b);
                }
            } catch (Exception e) {
                C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, e);
            }
        }

        @Override // com.one.cucumber.p278c.p279a.RunnableC8878f.AbstractC8881a
        /* renamed from: a */
        public void mo41419a(Throwable th) {
            C10722v.m36055a("上传封面密钥对获取失败", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41453a(final AmazonS3Client amazonS3Client) {
        if (!m41442b()) {
            C8866a.m41471a().execute(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$JxAQCc_Ufa6DDN2WeGrM6cXBAa8
                @Override // java.lang.Runnable
                public final void run() {
                    C8883h.this.m41441b(amazonS3Client);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41441b(AmazonS3Client amazonS3Client) {
        try {
            final SplitFileInfo.Block nextBlockWithoutUploadPath = this.f28853b.getSplitFileInfo().getNextBlockWithoutUploadPath();
            if (!m41442b()) {
                if (nextBlockWithoutUploadPath != null) {
                    String blockPath = nextBlockWithoutUploadPath.getBlockPath();
                    C10722v.m36055a("开始上传分片：" + nextBlockWithoutUploadPath);
                    String substring = blockPath.substring(blockPath.lastIndexOf("."));
                    StringBuilder sb = new StringBuilder();
                    sb.append("android/");
                    sb.append(C11990a.m31857a(blockPath + System.currentTimeMillis()));
                    sb.append(substring);
                    String sb2 = sb.toString();
                    File file = new File(blockPath);
                    ObjectMetadata objectMetadata = new ObjectMetadata();
                    objectMetadata.setContentLength(file.length());
                    PutObjectRequest putObjectRequest = new PutObjectRequest(this.f28856e, sb2, new FileInputStream(file), objectMetadata);
                    putObjectRequest.withCannedAcl(CannedAccessControlList.PublicRead);
                    if (!m41442b()) {
                        if (!C11999d.m31839a(amazonS3Client.mo63276a(putObjectRequest).m62621a())) {
                            C10722v.m36055a("图片上传完毕，后台保存路径：" + sb2);
                            ArrayList<SplitFileInfo.Block> blockPathList = this.f28853b.getSplitFileInfo().getBlockPathList();
                            int index = nextBlockWithoutUploadPath.getIndex();
                            SplitFileInfo.Block block = blockPathList.get(index);
                            block.setUploadPath(sb2);
                            blockPathList.set(index, block);
                            SplitFileInfo splitFileInfo = this.f28853b.getSplitFileInfo();
                            splitFileInfo.setBlockPathList(blockPathList);
                            this.f28853b.setSplitFileInfo(splitFileInfo);
                            C10722v.m36055a("开始上传，更新界面：上传状态：" + this.f28853b.getStatus());
                            this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$mTI7zoeYeohXz7GRXB6JdEZXufY
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8883h.this.m41438b(nextBlockWithoutUploadPath);
                                }
                            });
                            this.f28860i.post(new Runnable() { // from class: com.one.cucumber.c.a.-$$Lambda$h$zBKENWmBFDIg49GUL-8fRzSMa30
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8883h.this.m41445a(nextBlockWithoutUploadPath);
                                }
                            });
                            if (!m41442b()) {
                                m41453a(amazonS3Client);
                            }
                        }
                    }
                } else {
                    m41444a(this.f28853b);
                }
            }
        } catch (Exception e) {
            this.f28852a.mo38754a(this.f28853b, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41438b(SplitFileInfo.Block block) {
        this.f28852a.mo38758a(block, 1L, 1L, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41445a(SplitFileInfo.Block block) {
        this.f28852a.mo38753b(this.f28853b, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41444a(UploadInfo uploadInfo) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        final UploadInfo f = C8945d.m41265f(uploadInfo);
        if (f == null) {
            this.f28852a.mo38754a((UploadInfo) null, new NullPointerException("数据异常"));
            return;
        }
        f.setCoverVertical(uploadInfo.getCoverVertical());
        f.setCoverHorizontal(uploadInfo.getCoverHorizontal());
        C8945d.m41276a(f);
        C8949d c = C8940b.m41302c(C8915i.f29155aX, String.class);
        StringBuilder sb = new StringBuilder();
        ArrayList<LabelSearch.SubclassBean> tagIds = f.getTagIds();
        for (int i3 = 0; i3 < tagIds.size(); i3++) {
            sb.append(tagIds.get(i3).getId());
            if (i3 != tagIds.size() - 1) {
                sb.append(C16737c.f52602r);
            }
        }
        boolean z3 = f.getLocal() != null;
        int id = z3 ? f.getLocal().getId() : -1;
        boolean z4 = f.getCls() != null;
        int id2 = z4 ? f.getCls().getId() : -1;
        boolean z5 = f.getCharge() != null;
        int id3 = z5 ? f.getCharge().getId() : -1;
        int movId = f.getLinkVideo() != null ? f.getLinkVideo().getMovId() : -1;
        boolean z6 = f.getTalkBean() != null;
        int id4 = z6 ? f.getTalkBean().getId() : -1;
        if (uploadInfo.getUploadType() == 23501) {
            i = C11999d.m31839a(uploadInfo.getCoverVertical()) ? 1 : 3;
        } else {
            i = -1;
        }
        int i4 = i;
        if (uploadInfo.getUploadType() == 23502) {
            i4 = 2;
        }
        if (uploadInfo.getUploadType() == 23504) {
            i4 = uploadInfo.getFilePath().toLowerCase().endsWith(".mp4") ? 5 : 4;
        }
        int i5 = uploadInfo.getUploadType() == 23503 ? 6 : i4;
        int i6 = movId;
        if (i5 == 2 || i5 == 4 || i5 == 6) {
            z = z6;
            StringBuilder sb2 = new StringBuilder();
            if (i5 == 6) {
                ArrayList<SplitFileInfo.Block> blockPathList = uploadInfo.getSplitFileInfo().getBlockPathList();
                z2 = z5;
                i2 = id3;
                for (int i7 = 0; i7 < blockPathList.size(); i7++) {
                    sb2.append("/");
                    sb2.append(this.f28856e);
                    sb2.append("/");
                    sb2.append(blockPathList.get(i7).getUploadPath());
                    if (i7 != blockPathList.size() - 1) {
                        sb2.append(C16737c.f52602r);
                    }
                }
            } else {
                z2 = z5;
                i2 = id3;
                sb2.append("/");
                sb2.append(this.f28856e);
                sb2.append("/");
                sb2.append(uploadInfo.getPathKey());
            }
            c.m41250a("verticalLarge", sb2.toString());
        } else {
            z = z6;
            C8949d a = c.m41249a("horizontalLarge", "/" + this.f28856e + "/" + f.getCoverHorizontal(), !C11999d.m31839a(f.getCoverHorizontal()));
            C8949d a2 = a.m41249a("verticalLarge", "/" + this.f28856e + "/" + f.getCoverVertical(), !C11999d.m31839a(f.getCoverVertical()));
            a2.m41250a("shard", "/" + this.f28856e + "/" + this.f28853b.getPathKey());
            z2 = z5;
            i2 = id3;
        }
        c.m41249a("movSnOri", f.getCode(), !C11999d.m31839a(f.getCode())).m41249a("movName", f.getTitle(), !C11999d.m31839a(f.getTitle())).m41249a(C17720u.f56305ac, f.getHash(), !C11999d.m31839a(f.getHash())).m41249a("actor", f.getActor(), !C11999d.m31839a(f.getActor())).m41249a("movDesc", f.getInfo(), !C11999d.m31839a(f.getInfo())).m41249a("tagids", sb.toString(), !C11999d.m31839a(sb.toString())).m41249a("mins", Integer.valueOf(f.getTime()), f.getTime() != -1).m41249a("suffix", f.getSuffix(), !C11999d.m31839a(f.getSuffix())).m41249a("localId", Integer.valueOf(id), z3).m41249a("movCls", Integer.valueOf(id2), z4).m41250a("resourceType", Integer.valueOf(i5)).m41249a("movPackageId", Integer.valueOf(i2), z2).m41249a("topicId", Integer.valueOf(id4), z).m41249a("originalMovId", Integer.valueOf(i6), i6 != -1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("\n");
        Map<String, Object> c2 = c.m41246c();
        for (String str : c2.keySet()) {
            Object obj = c2.get(str);
            sb3.append(str);
            sb3.append(": ");
            sb3.append(obj);
            sb3.append("\n");
        }
        C10722v.m36055a("视频信息上传参数：" + ((Object) sb3));
        c.m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.c.a.h.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z7) {
                C8883h.this.f28853b = null;
                C8883h.this.f28852a.mo38757a(f);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10722v.m36055a("视频信息上传错误", th);
                C10650ay.m36467a("视频上传失败");
                C8883h.this.f28852a.mo38754a(C8883h.this.f28853b, th);
            }
        });
    }
}
