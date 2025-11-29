package com.seven.movie.im.app.service;

import android.content.Context;
import android.os.Handler;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.service.WorkCodeInfoCallBack;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0014\u0010,\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.J\u000e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020/J\b\u00102\u001a\u00020*H\u0002J.\u00103\u001a\u00020*2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\n\b\u0002\u00108\u001a\u0004\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u000109J\u000e\u0010;\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u000e\u0010<\u001a\u00020*2\u0006\u00104\u001a\u000205J\u0016\u0010=\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010>\u001a\u000207J\u0010\u0010?\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/seven/movie/im/app/service/IUploadManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "conversionRenameService", "Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "getConversionRenameService", "()Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "conversionRenameService$delegate", "Lkotlin/Lazy;", "mHandler", "Landroid/os/Handler;", "mRunnable", "Ljava/lang/Runnable;", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getSelectPicService", "()Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "selectPicService$delegate", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "workCodeInfoCallBack", "Lcom/seven/movie/commonservice/im/service/WorkCodeInfoCallBack;", "addImageOrCamera", "", "addImageOrVideo", "addImgPostFile", "cPostFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "addVideoPostFile", "videoPostFile", "initRunabale", "sendPost", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "fromType", "", "workOrder", "", "logPath", "setListener", "setVideoInfo", "showPostFileView", "viewType", "uploadLog", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IUploadManager {
    @Nullable
    private Context context;
    private final Lazy conversionRenameService$delegate = LazyKt.lazy(IUploadManager$conversionRenameService$2.INSTANCE);
    private final Handler mHandler = new Handler();
    private Runnable mRunnable;
    @NotNull
    private PhoneMedia phoneMedia = new PhoneMedia();
    @NotNull
    private final Lazy popupWindowService$delegate = LazyKt.lazy(IUploadManager$popupWindowService$2.INSTANCE);
    private final Lazy selectPicService$delegate = LazyKt.lazy(IUploadManager$selectPicService$2.INSTANCE);
    private final Lazy uploadService$delegate = LazyKt.lazy(IUploadManager$uploadService$2.INSTANCE);
    private WorkCodeInfoCallBack workCodeInfoCallBack;

    private final ConversionRenameService getConversionRenameService() {
        return (ConversionRenameService) this.conversionRenameService$delegate.getValue();
    }

    private final SelectPicService getSelectPicService() {
        return (SelectPicService) this.selectPicService$delegate.getValue();
    }

    private final UploadService getUploadService() {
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
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void addImageOrCamera() {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = new PostFile();
        getSelectPicService().selectPicture(1, true, new ArrayList(), new IUploadManager$addImageOrCamera$1(this, objectRef));
    }

    public final void addImageOrVideo() {
        getPopupWindowService().choosePostFileType(this.context, new IUploadManager$addImageOrVideo$1(this));
    }

    public final void showPostFileView(@NotNull PhoneMedia phoneMedia, int i) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        if (i == 1) {
            phoneMedia = new ObjectRef();
            phoneMedia.element = new PostFile();
            getSelectPicService().selectPicture(1, new ArrayList(), new IUploadManager$showPostFileView$1(this, phoneMedia));
        } else if (i == 2) {
            getSelectPicService().selectVideo(phoneMedia, new IUploadManager$showPostFileView$2(this));
        }
    }

    public final void addImgPostFile(@NotNull List<PostFile> list) {
        Intrinsics.checkNotNullParameter(list, "cPostFiles");
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = new PostContent();
        list = CollectionsKt.listOf(((PostFile) list.get(0)).getFilePath());
        ConversionRenameService conversionRenameService = getConversionRenameService();
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        conversionRenameService.getCompressPic(context, list, new IUploadManager$addImgPostFile$1(this, objectRef));
    }

    public final void addVideoPostFile(@NotNull PostFile postFile) {
        Intrinsics.checkNotNullParameter(postFile, "videoPostFile");
        PostContent postContent = new PostContent();
        postContent.setCoverImg(postFile.getCoverVideoPath());
        postContent.setVodPath(postFile.getFilePath());
        setVideoInfo(postContent);
    }

    public final void setVideoInfo(@NotNull PostContent postContent) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        getConversionRenameService().getVideoInfo(postContent, new IUploadManager$setVideoInfo$1(this, postContent));
    }

    public static /* synthetic */ void sendPost$default(IUploadManager iUploadManager, PostContent postContent, int i, String str, String str2, int i2, Object obj) {
        String str3 = "";
        if ((i2 & 4) != null) {
            str = str3;
        }
        if ((i2 & 8) != 0) {
            str2 = str3;
        }
        iUploadManager.sendPost(postContent, i, str, str2);
    }

    public final void sendPost(@NotNull PostContent postContent, int i, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        str = new UploadTask();
        str.setDimension(postContent.getDimension());
        str.setDuration(postContent.getDuration());
        str.setRotate(postContent.getRotate());
        str.setTotalSize(postContent.getSize());
        str.setLocalImages(postContent.getImgs());
        str.setVideoLocalUrl(postContent.getVodPath());
        str.setFromType(i);
        str.setType(5);
        str.setImgLocalUrl(postContent.getCoverImg());
        postContent = new LinkedList();
        if (i == 106) {
            if (str2 != null) {
                postContent.add(str2);
            }
            str.setLogPath(1);
        }
        str.setLocalLogPaths(postContent);
        getUploadService().setUploadTask(str);
        getUploadService().startUploadVideo(str);
        getPopupWindowService().uploadProgressBar(this.context, new IUploadManager$sendPost$2(this));
        initRunabale();
        this.mHandler.postDelayed(this.mRunnable, 300);
    }

    public final void uploadLog(@Nullable String str) {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = "";
        getConversionRenameService().getLogInfo(new IUploadManager$uploadLog$1(this, objectRef, str));
    }

    private final void initRunabale() {
        this.mRunnable = new IUploadManager$initRunabale$1(this);
    }

    public final void setListener(@NotNull WorkCodeInfoCallBack workCodeInfoCallBack) {
        Intrinsics.checkNotNullParameter(workCodeInfoCallBack, "workCodeInfoCallBack");
        this.workCodeInfoCallBack = workCodeInfoCallBack;
    }
}
