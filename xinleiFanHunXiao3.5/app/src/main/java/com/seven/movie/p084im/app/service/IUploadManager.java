package com.seven.movie.p084im.app.service;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.p071im.service.WorkCodeInfoCallBack;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0014\u0010,\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.J\u000e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020/J\b\u00102\u001a\u00020*H\u0002J.\u00103\u001a\u00020*2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\n\b\u0002\u00108\u001a\u0004\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u000109J\u000e\u0010;\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u000e\u0010<\u001a\u00020*2\u0006\u00104\u001a\u000205J\u0016\u0010=\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010>\u001a\u000207J\u0010\u0010?\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, m104d2 = {"Lcom/seven/movie/im/app/service/IUploadManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "conversionRenameService", "Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "getConversionRenameService", "()Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "conversionRenameService$delegate", "Lkotlin/Lazy;", "mHandler", "Landroid/os/Handler;", "mRunnable", "Ljava/lang/Runnable;", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getSelectPicService", "()Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "selectPicService$delegate", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "workCodeInfoCallBack", "Lcom/seven/movie/commonservice/im/service/WorkCodeInfoCallBack;", "addImageOrCamera", "", "addImageOrVideo", "addImgPostFile", "cPostFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "addVideoPostFile", "videoPostFile", "initRunabale", "sendPost", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "fromType", "", "workOrder", "", "logPath", "setListener", "setVideoInfo", "showPostFileView", "viewType", "uploadLog", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.IUploadManager */
/* loaded from: classes13.dex */
public final class IUploadManager {
    @Nullable
    private Context context;
    private final Lazy conversionRenameService$delegate;
    private Runnable mRunnable;
    @NotNull
    private final Lazy popupWindowService$delegate;
    private final Lazy selectPicService$delegate;
    private final Lazy uploadService$delegate;
    private WorkCodeInfoCallBack workCodeInfoCallBack;
    @NotNull
    private PhoneMedia phoneMedia = new PhoneMedia();
    private final Handler mHandler = new Handler();

    private final ConversionRenameService getConversionRenameService() {
        return (ConversionRenameService) this.conversionRenameService$delegate.getValue();
    }

    private final SelectPicService getSelectPicService() {
        return (SelectPicService) this.selectPicService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    @NotNull
    public final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    @NotNull
    public final PhoneMedia getPhoneMedia() {
        return this.phoneMedia;
    }

    public final void setPhoneMedia(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "<set-?>");
        this.phoneMedia = phoneMedia;
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    public final void setContext(@Nullable Context context) {
        this.context = context;
    }

    public IUploadManager(@NotNull Context context) {
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(IUploadManager$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(IUploadManager$uploadService$2.INSTANCE);
        this.uploadService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(IUploadManager$selectPicService$2.INSTANCE);
        this.selectPicService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(IUploadManager$conversionRenameService$2.INSTANCE);
        this.conversionRenameService$delegate = lazy4;
        this.context = context;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonres.entity.PostFile] */
    public final void addImageOrCamera() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new PostFile();
        getSelectPicService().selectPicture(1, true, new ArrayList(), new CallbackSelectMedia() { // from class: com.seven.movie.im.app.service.IUploadManager$addImageOrCamera$1
            @Override // com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia
            public void selectMedia(@NotNull List<PhoneMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IUploadManager.this.addImgPostFile(((PostFile) objectRef.element).toPostFiles(result));
            }
        });
    }

    public final void addImageOrVideo() {
        getPopupWindowService().choosePostFileType(this.context, new OnSelect() { // from class: com.seven.movie.im.app.service.IUploadManager$addImageOrVideo$1
            @Override // com.seven.movie.commonservice.dialog.service.OnSelect
            public final void select(int i) {
                int i2 = i == 0 ? 1 : 2;
                IUploadManager iUploadManager = IUploadManager.this;
                iUploadManager.showPostFileView(iUploadManager.getPhoneMedia(), i2);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.seven.movie.commonres.entity.PostFile] */
    public final void showPostFileView(@NotNull PhoneMedia phoneMedia, int i) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        if (i == 1) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new PostFile();
            getSelectPicService().selectPicture(1, new ArrayList(), new CallbackSelectMedia() { // from class: com.seven.movie.im.app.service.IUploadManager$showPostFileView$1
                @Override // com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia
                public void selectMedia(@NotNull List<PhoneMedia> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IUploadManager.this.addImgPostFile(((PostFile) objectRef.element).toPostFiles(result));
                }
            });
        } else if (i == 2) {
            getSelectPicService().selectVideo(phoneMedia, new CallbackSelectMedia() { // from class: com.seven.movie.im.app.service.IUploadManager$showPostFileView$2
                @Override // com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia
                public void selectMedia(@NotNull List<PhoneMedia> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IUploadManager.this.addVideoPostFile(new PostFile().toPostFile(result.get(0)));
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonservice.community.bean.PostContent] */
    public final void addImgPostFile(@NotNull List<PostFile> cPostFiles) {
        List<String> listOf;
        Intrinsics.checkNotNullParameter(cPostFiles, "cPostFiles");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new PostContent();
        listOf = CollectionsKt__CollectionsJVMKt.listOf(cPostFiles.get(0).getFilePath());
        ConversionRenameService conversionRenameService = getConversionRenameService();
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        conversionRenameService.getCompressPic(context, listOf, new NetModelCallback<ArrayList<String>>() { // from class: com.seven.movie.im.app.service.IUploadManager$addImgPostFile$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable ArrayList<String> arrayList) {
                ((PostContent) objectRef.element).setImgs(arrayList);
                IUploadManager.sendPost$default(IUploadManager.this, (PostContent) objectRef.element, 105, null, null, 12, null);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                ToastUtils.showShort(str);
            }
        });
    }

    public final void addVideoPostFile(@NotNull PostFile videoPostFile) {
        Intrinsics.checkNotNullParameter(videoPostFile, "videoPostFile");
        PostContent postContent = new PostContent();
        postContent.setCoverImg(videoPostFile.getCoverVideoPath());
        postContent.setVodPath(videoPostFile.getFilePath());
        setVideoInfo(postContent);
    }

    public final void setVideoInfo(@NotNull final PostContent postContent) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        getConversionRenameService().getVideoInfo(postContent, new NetModelCallback<PostContent>() { // from class: com.seven.movie.im.app.service.IUploadManager$setVideoInfo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable PostContent postContent2) {
                IUploadManager.sendPost$default(IUploadManager.this, postContent, 105, null, null, 12, null);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                if (str != null) {
                    ToastUtils.showShort(str);
                }
            }
        });
    }

    public static /* synthetic */ void sendPost$default(IUploadManager iUploadManager, PostContent postContent, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        iUploadManager.sendPost(postContent, i, str, str2);
    }

    public final void sendPost(@NotNull PostContent postContent, int i, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        UploadTask uploadTask = new UploadTask();
        uploadTask.setDimension(postContent.getDimension());
        uploadTask.setDuration(postContent.getDuration());
        uploadTask.setRotate(postContent.getRotate());
        uploadTask.setTotalSize(postContent.getSize());
        uploadTask.setLocalImages(postContent.getImgs());
        uploadTask.setVideoLocalUrl(postContent.getVodPath());
        uploadTask.setFromType(i);
        uploadTask.setType(5);
        uploadTask.setImgLocalUrl(postContent.getCoverImg());
        LinkedList<String> linkedList = new LinkedList<>();
        if (i == 106) {
            if (str2 != null) {
                linkedList.add(str2);
            }
            uploadTask.setLogPath(true);
        }
        uploadTask.setLocalLogPaths(linkedList);
        getUploadService().setUploadTask(uploadTask);
        getUploadService().startUploadVideo(uploadTask);
        getPopupWindowService().uploadProgressBar(this.context, new View.OnClickListener() { // from class: com.seven.movie.im.app.service.IUploadManager$sendPost$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IUploadManager.this.getPopupWindowService().cancelUploadView(IUploadManager.this.getContext(), new OnConfirm() { // from class: com.seven.movie.im.app.service.IUploadManager$sendPost$2.1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public final void onConfirm() {
                        UploadService uploadService;
                        UploadService uploadService2;
                        uploadService = IUploadManager.this.getUploadService();
                        uploadService.cancelUploadTask();
                        uploadService2 = IUploadManager.this.getUploadService();
                        uploadService2.deleteAllTask();
                        IUploadManager.this.getPopupWindowService().hiddenUploadLoading();
                    }
                }, C46342.INSTANCE);
            }

            @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "onConfirm"}, m103k = 3, m102mv = {1, 4, 0})
            /* renamed from: com.seven.movie.im.app.service.IUploadManager$sendPost$2$2 */
            /* loaded from: classes13.dex */
            static final class C46342 implements OnConfirm {
                public static final C46342 INSTANCE = new C46342();

                C46342() {
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public final void onConfirm() {
                    ToastUtils.showShort("已取消上传");
                }
            }
        });
        initRunabale();
        this.mHandler.postDelayed(this.mRunnable, 300L);
    }

    public final void uploadLog(@Nullable final String str) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        getConversionRenameService().getLogInfo(new NetModelCallback<String>() { // from class: com.seven.movie.im.app.service.IUploadManager$uploadLog$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onSuccess(@Nullable String str2) {
                Ref.ObjectRef objectRef2 = objectRef;
                T t = str2;
                if (str2 == null) {
                    t = "";
                }
                objectRef2.element = t;
                IUploadManager.this.sendPost(new PostContent(), 106, str, (String) objectRef.element);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                if (!VideoPathUtils.isLogExists()) {
                    ToastUtils.showShort("无错误日志！");
                }
            }
        });
    }

    private final void initRunabale() {
        this.mRunnable = new Runnable() { // from class: com.seven.movie.im.app.service.IUploadManager$initRunabale$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadService uploadService;
                uploadService = IUploadManager.this.getUploadService();
                uploadService.setListener(new DownloadCallBack() { // from class: com.seven.movie.im.app.service.IUploadManager$initRunabale$1.1
                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void success(@NotNull String videoUrl) {
                        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onProgress(int i) {
                        IUploadManager.this.getPopupWindowService().setUploadProgress(i, 1);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void workOrdersuccess(@Nullable UploadTask uploadTask) {
                        List<String> images;
                        WorkCodeInfoCallBack workCodeInfoCallBack;
                        WorkCodeInfoCallBack workCodeInfoCallBack2;
                        WorkCodeInfoCallBack workCodeInfoCallBack3;
                        IUploadManager.this.getPopupWindowService().setUploadProgress(100L, 3);
                        IUploadManager.this.getPopupWindowService().hiddenUploadLoading();
                        String str = null;
                        if ((uploadTask != null ? uploadTask.getLogPaths() : null) != null && uploadTask.getLogPaths().size() > 0) {
                            ToastUtils.showShort("上传日志成功");
                            if (uploadTask != null) {
                                str = uploadTask.getLogNames();
                            }
                            workCodeInfoCallBack3 = IUploadManager.this.workCodeInfoCallBack;
                            if (workCodeInfoCallBack3 != null) {
                                workCodeInfoCallBack3.getUploadLogName(str);
                            }
                        } else if (!TextUtils.isEmpty(uploadTask != null ? uploadTask.getVideoUrl() : null)) {
                            workCodeInfoCallBack2 = IUploadManager.this.workCodeInfoCallBack;
                            if (workCodeInfoCallBack2 != null) {
                                String videoUrl = uploadTask != null ? uploadTask.getVideoUrl() : null;
                                if (uploadTask != null) {
                                    str = uploadTask.getImgUrl();
                                }
                                workCodeInfoCallBack2.getVideoInfo(videoUrl, str);
                            }
                        } else if (uploadTask != null && (images = uploadTask.getImages()) != null) {
                            for (String str2 : images) {
                                workCodeInfoCallBack = IUploadManager.this.workCodeInfoCallBack;
                                if (workCodeInfoCallBack != null) {
                                    workCodeInfoCallBack.getImgInfo(str2);
                                }
                            }
                        }
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onFail(@NotNull String code) {
                        UploadService uploadService2;
                        UploadService uploadService3;
                        Intrinsics.checkNotNullParameter(code, "code");
                        IUploadManager.this.getPopupWindowService().hiddenUploadLoading();
                        uploadService2 = IUploadManager.this.getUploadService();
                        uploadService2.cancelUploadTask();
                        uploadService3 = IUploadManager.this.getUploadService();
                        uploadService3.deleteAllTask();
                        ToastUtils.showShort(code);
                    }
                });
            }
        };
    }

    public final void setListener(@NotNull WorkCodeInfoCallBack workCodeInfoCallBack) {
        Intrinsics.checkNotNullParameter(workCodeInfoCallBack, "workCodeInfoCallBack");
        this.workCodeInfoCallBack = workCodeInfoCallBack;
    }
}
