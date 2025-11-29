package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.common.use.util.EncryptUtils;
import com.facebook.common.util.UriUtil;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.community.app.service.CommunityModelServiceImpl;
import com.seven.movie.community.mvp.contract.PostCommunityContract;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J \u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002J\u0010\u00102\u001a\u00020,2\u0006\u00103\u001a\u000204H\u0014J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J.\u00107\u001a\u00020,2\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<J$\u0010>\u001a\u00020,2\u0006\u00108\u001a\u00020.2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020!0@2\u0006\u0010;\u001a\u00020<J\u0018\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020<H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%¨\u0006E"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/PostCommunityPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$Model;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/PostCommunityContract$Model;Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;)V", "communityModelService", "Lcom/seven/movie/community/app/service/CommunityModelServiceImpl;", "defaultSelectedTagIds", "", "getDefaultSelectedTagIds", "()[I", "setDefaultSelectedTagIds", "([I)V", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "getPostFiles", "()Ljava/util/List;", "setPostFiles", "(Ljava/util/List;)V", "tags", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "getTags", "setTags", "type", "", "getType", "()I", "setType", "(I)V", "uploadMinioService", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "viewType", "getViewType", "setViewType", "getVideoInfo", "", "moviePath", "", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPostData", "initTag", "sendApplyMovie", UriUtil.LOCAL_CONTENT_SCHEME, "money", "movieTimeStatus", "agreeNotice", "", "uploadTask", "sendPost", "tagIndexs", "", "setVideoInfo", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "isPostContent", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class PostCommunityPresenter extends HLWBasePresenter<PostCommunityContract.Model, PostCommunityContract.View> {
    private CommunityModelServiceImpl communityModelService;
    @Nullable
    private int[] defaultSelectedTagIds;
    @NotNull
    private PhoneMedia phoneMedia = new PhoneMedia();
    @Nullable
    private List<PostFile> postFiles;
    @Nullable
    private List<TagRep> tags;
    private int type;
    private UploadMinioService uploadMinioService;
    private int viewType;

    public static final /* synthetic */ PostCommunityContract.View access$getMRootView$p(PostCommunityPresenter postCommunityPresenter) {
        return (PostCommunityContract.View) postCommunityPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PostCommunityPresenter(@NotNull PostCommunityContract.Model model, @NotNull PostCommunityContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final List<PostFile> getPostFiles() {
        return this.postFiles;
    }

    public final void setPostFiles(@Nullable List<PostFile> list) {
        this.postFiles = list;
    }

    @Nullable
    public final List<TagRep> getTags() {
        return this.tags;
    }

    public final void setTags(@Nullable List<TagRep> list) {
        this.tags = list;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final void setViewType(int i) {
        this.viewType = i;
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
    public final int[] getDefaultSelectedTagIds() {
        return this.defaultSelectedTagIds;
    }

    public final void setDefaultSelectedTagIds(@Nullable int[] iArr) {
        this.defaultSelectedTagIds = iArr;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        initPostData();
        initTag();
        this.defaultSelectedTagIds = dataBundle.getIntArrayExtra(RouterHub.CommunityComponent.ARGS_COMMUNITY_POST_TAG_IDS);
        boolean z = false;
        this.type = dataBundle.getIntExtra(RouterHub.CommunityComponent.ARGS_COMMUNITY_POST_TYPE, 0);
        PostCommunityContract.View view = (PostCommunityContract.View) this.mRootView;
        if (this.type == 0) {
            z = true;
        }
        view.setTypeBtn(z);
        if (this.type == 2) {
            ((PostCommunityContract.View) this.mRootView).setApplyMovieStatus();
        }
    }

    private final void initPostData() {
        this.uploadMinioService = (UploadMinioService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_INFO_SERVICE);
        ((PostCommunityContract.View) this.mRootView).showLoadingView();
        UploadMinioService uploadMinioService = this.uploadMinioService;
        if (uploadMinioService != null) {
            ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            uploadMinioService.getPostsUploadMinioToken(composeNoLoading, new NetModelCallback<UploadMinioTokenp>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$initPostData$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(@Nullable UploadMinioTokenp uploadMinioTokenp) {
                    int i = 0;
                    PostCommunityPresenter.this.getPhoneMedia().setMaxDuration(uploadMinioTokenp != null ? uploadMinioTokenp.getUploadMaxDuration() : 0);
                    PostCommunityPresenter.this.getPhoneMedia().setMinDuration(uploadMinioTokenp != null ? uploadMinioTokenp.getUploadMinDuration() : 0);
                    PhoneMedia phoneMedia = PostCommunityPresenter.this.getPhoneMedia();
                    if (uploadMinioTokenp != null) {
                        i = uploadMinioTokenp.getUploadMaxSize();
                    }
                    phoneMedia.setFileMaxSize(i);
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).setPhoneMedia(PostCommunityPresenter.this.getPhoneMedia());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTag() {
        this.communityModelService = new CommunityModelServiceImpl();
        CommunityModelServiceImpl communityModelServiceImpl = this.communityModelService;
        if (communityModelServiceImpl != 0) {
            ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            communityModelServiceImpl.queryAllTag(composeNoLoading, new BizCallback<List<? extends TagRep>>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$initTag$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends TagRep> list) {
                    onSuccess2((List<TagRep>) list);
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
                    r3 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r3);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
                    r3 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList((java.util.Collection) r3);
                 */
                /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onSuccess2(@org.jetbrains.annotations.Nullable java.util.List<com.seven.movie.commonservice.community.bean.TagRep> r3) {
                    /*
                        r2 = this;
                        com.seven.movie.commonservice.common.BizCallback.CC.$default$onSuccess(r2, r3)
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        com.seven.movie.community.mvp.contract.PostCommunityContract$View r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.access$getMRootView$p(r0)
                        r0.hiddenLoading()
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        java.util.ArrayList r1 = new java.util.ArrayList
                        r1.<init>()
                        r0.setTags(r1)
                        if (r3 == 0) goto L_0x0029
                        java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r3)
                        if (r3 == 0) goto L_0x0029
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        java.util.List r0 = r0.getTags()
                        if (r0 == 0) goto L_0x0029
                        r0.addAll(r3)
                    L_0x0029:
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r3 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        java.util.List r3 = r3.getTags()
                        if (r3 == 0) goto L_0x0046
                        java.util.List r3 = kotlin.collections.CollectionsKt.toList(r3)
                        if (r3 == 0) goto L_0x0046
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        com.seven.movie.community.mvp.contract.PostCommunityContract$View r0 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.access$getMRootView$p(r0)
                        com.seven.movie.community.mvp.presenter.PostCommunityPresenter r1 = com.seven.movie.community.mvp.presenter.PostCommunityPresenter.this
                        int[] r1 = r1.getDefaultSelectedTagIds()
                        r0.showTag(r3, r1)
                    L_0x0046:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$initTag$1.onSuccess2(java.util.List):void");
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.seven.movie.commonservice.community.bean.PostContent] */
    public final void sendPost(@NotNull String content, @NotNull Set<Integer> tagIndexs, boolean z) {
        String path;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(tagIndexs, "tagIndexs");
        this.postFiles = ((PostCommunityContract.View) this.mRootView).getPostfile();
        if (content.length() == 0) {
            ((PostCommunityContract.View) this.mRootView).showMessage("请输入文字");
            return;
        }
        List<PostFile> list = this.postFiles;
        if (list == null || list.isEmpty()) {
            ((PostCommunityContract.View) this.mRootView).showMessage("请选择上传附件");
            return;
        }
        List<PostFile> list2 = this.postFiles;
        if (list2 != null && list2.size() == 1) {
            List<PostFile> list3 = this.postFiles;
            PostFile postFile = list3 != null ? list3.get(0) : null;
            if (postFile != null && postFile.getViewType() == 0) {
                ((PostCommunityContract.View) this.mRootView).showMessage("请选择上传附件");
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!tagIndexs.isEmpty()) {
            for (Integer num : tagIndexs) {
                int intValue = num.intValue();
                List<TagRep> list4 = this.tags;
                TagRep tagRep = list4 != null ? list4.get(intValue) : null;
                arrayList.add(Integer.valueOf(tagRep != null ? tagRep.getId() : 0));
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new PostContent();
        String encryptMD5ToString = EncryptUtils.encryptMD5ToString(String.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(encryptMD5ToString, "EncryptUtils.encryptMD5T…tTimeMillis().toString())");
        ((PostContent) objectRef.element).setSn(encryptMD5ToString);
        ((PostContent) objectRef.element).setPostsContent(content);
        ((PostContent) objectRef.element).setTagIds(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<PostFile> list5 = this.postFiles;
        if (list5 != null) {
            for (PostFile postFile2 : list5) {
                int intValue2 = (postFile2 != null ? Integer.valueOf(postFile2.getViewType()) : null).intValue();
                if (intValue2 == 1) {
                    if (VideoPathUtils.isContent(postFile2.getFilePath())) {
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        path = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(postFile2.getFilePath()));
                    } else {
                        path = postFile2.getFilePath();
                    }
                    Intrinsics.checkNotNullExpressionValue(path, "path");
                    arrayList2.add(path);
                } else if (intValue2 == 2) {
                    ((PostContent) objectRef.element).setCoverImg(postFile2 != null ? postFile2.getCoverVideoPath() : null);
                    ((PostContent) objectRef.element).setVodPath(postFile2 != null ? postFile2.getFilePath() : null);
                }
            }
        }
        ((PostContent) objectRef.element).setImgs(arrayList2);
        if (!z) {
            ((PostCommunityContract.View) this.mRootView).showMessage("请先阅读并同意\"发帖须知\"");
            return;
        }
        ((PostCommunityContract.View) this.mRootView).showLoadingView();
        CommunityModelServiceImpl communityModelServiceImpl = this.communityModelService;
        if (communityModelServiceImpl != null) {
            communityModelServiceImpl.checkPostsUser(new BizCallback<Object>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$sendPost$2
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onSuccess(@Nullable Object obj) {
                    BizCallback.CC.$default$onSuccess(this, obj);
                    if (!TextUtils.isEmpty(((PostContent) objectRef.element).getVodPath())) {
                        PostCommunityPresenter.this.setVideoInfo((PostContent) objectRef.element, true);
                        return;
                    }
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).showSendPost((PostContent) objectRef.element, true);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                    PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.seven.movie.commonservice.community.bean.PostContent] */
    public final void sendApplyMovie(@NotNull String content, @NotNull String money, int i, boolean z, boolean z2) {
        String path;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(money, "money");
        this.postFiles = ((PostCommunityContract.View) this.mRootView).getPostfile();
        if (content.length() == 0) {
            ((PostCommunityContract.View) this.mRootView).showMessage("请输入文字");
            return;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        int askVideoMaxPrice = sessionBrand != null ? sessionBrand.getAskVideoMaxPrice() : 0;
        int askVideoMinPrice = sessionBrand != null ? sessionBrand.getAskVideoMinPrice() : 0;
        int realMoney = MoneyUtils.getRealMoney(money);
        if (realMoney < askVideoMinPrice || realMoney > askVideoMaxPrice) {
            ((PostCommunityContract.View) this.mRootView).showMessage("求片金額不符");
            return;
        }
        FindMyWalletp findMyWalletInfo = MoneyDataHelper.getFindMyWalletInfo();
        Intrinsics.checkNotNullExpressionValue(findMyWalletInfo, "MoneyDataHelper.getFindMyWalletInfo()");
        if (findMyWalletInfo.getBalance() < realMoney) {
            ((PostCommunityContract.View) this.mRootView).showMessage("余额不足");
        } else if (i == -1) {
            ((PostCommunityContract.View) this.mRootView).showMessage("请选择到期时限");
        } else {
            List<PostFile> list = this.postFiles;
            if (list == null || list.isEmpty()) {
                ((PostCommunityContract.View) this.mRootView).showMessage("请选择上传附件");
                return;
            }
            List<PostFile> list2 = this.postFiles;
            if (list2 != null && list2.size() == 1) {
                List<PostFile> list3 = this.postFiles;
                PostFile postFile = list3 != null ? list3.get(0) : null;
                if (postFile != null && postFile.getViewType() == 0) {
                    ((PostCommunityContract.View) this.mRootView).showMessage("请选择上传附件");
                    return;
                }
            }
            if (!z) {
                ((PostCommunityContract.View) this.mRootView).showMessage("请先阅读并同意\"发帖须知\"");
            } else if (!z2) {
                ((PostCommunityContract.View) this.mRootView).showMessage("当前已有任务正在上传，请稍后尝试");
            } else {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new PostContent();
                ((PostContent) objectRef.element).setAskContent(content);
                ArrayList arrayList = new ArrayList();
                ((PostContent) objectRef.element).setBounty(realMoney * 100);
                ((PostContent) objectRef.element).setEndDay(i);
                List<PostFile> list4 = this.postFiles;
                if (list4 != null) {
                    for (PostFile postFile2 : list4) {
                        int intValue = (postFile2 != null ? Integer.valueOf(postFile2.getViewType()) : null).intValue();
                        if (intValue == 1) {
                            if (VideoPathUtils.isContent(postFile2.getFilePath())) {
                                AppManager appManager = AppManager.getAppManager();
                                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                                path = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(postFile2.getFilePath()));
                            } else {
                                path = postFile2.getFilePath();
                            }
                            Intrinsics.checkNotNullExpressionValue(path, "path");
                            arrayList.add(path);
                        } else if (intValue == 2) {
                            ((PostContent) objectRef.element).setCoverImg(postFile2 != null ? postFile2.getCoverVideoPath() : null);
                            ((PostContent) objectRef.element).setVodPath(postFile2 != null ? postFile2.getFilePath() : null);
                        }
                    }
                }
                ((PostContent) objectRef.element).setImgs(arrayList);
                if (!z) {
                    ((PostCommunityContract.View) this.mRootView).showMessage("请先阅读并同意\"发帖须知\"");
                    return;
                }
                ((PostCommunityContract.View) this.mRootView).showLoadingView();
                CommunityModelServiceImpl communityModelServiceImpl = this.communityModelService;
                if (communityModelServiceImpl != null) {
                    communityModelServiceImpl.checkPostsUser(new BizCallback<Object>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$sendApplyMovie$2
                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public /* synthetic */ void onError() {
                            BizCallback.CC.$default$onError(this);
                        }

                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public /* synthetic */ void onError(String str) {
                            BizCallback.CC.$default$onError(this, str);
                        }

                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public /* synthetic */ void onProgress() {
                            BizCallback.CC.$default$onProgress(this);
                        }

                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public /* synthetic */ void onSuccess() {
                            BizCallback.CC.$default$onSuccess(this);
                        }

                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public void onSuccess(@Nullable Object obj) {
                            BizCallback.CC.$default$onSuccess(this, obj);
                            if (!TextUtils.isEmpty(((PostContent) objectRef.element).getVodPath())) {
                                PostCommunityPresenter.this.setVideoInfo((PostContent) objectRef.element, false);
                                return;
                            }
                            PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                            PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).showSendPost((PostContent) objectRef.element, false);
                        }

                        @Override // com.seven.movie.commonservice.common.BizCallback
                        public void onError(int i2) {
                            BizCallback.CC.$default$onError(this, i2);
                            PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVideoInfo(final PostContent postContent, final boolean z) {
        Observable.create(new ObservableOnSubscribe<VideoInfo>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$setVideoInfo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(@NotNull ObservableEmitter<VideoInfo> it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                PostCommunityPresenter.this.getVideoInfo(postContent.getVodPath(), it2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<VideoInfo>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$setVideoInfo$2
            public final void accept(VideoInfo it2) {
                PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
                LocalVideoInfo localVideoInfo = new LocalVideoInfo(postContent.getVodPath());
                PostContent postContent2 = postContent;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                postContent2.setDuration(it2.getDuration());
                postContent.setSize(localVideoInfo.getSize() / 1024);
                postContent.setRotate(it2.getRotate());
                postContent.setDimension(localVideoInfo.getDimension());
                PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).showSendPost(postContent, z);
            }
        }, new Consumer<Throwable>() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$setVideoInfo$3
            public final void accept(Throwable th) {
                PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getVideoInfo(String str, final ObservableEmitter<VideoInfo> observableEmitter) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new ConcatVideoListener() { // from class: com.seven.movie.community.mvp.presenter.PostCommunityPresenter$getVideoInfo$1
            @Override // com.ffmpeg.util.ConcatVideoListener
            public /* synthetic */ void onProgress(int i) {
                ConcatVideoListener.CC.$default$onProgress(this, i);
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onSuccess(@Nullable String str2) {
                observableEmitter.onComplete();
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onError(int i) {
                observableEmitter.onError(new Throwable());
                PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).showMessage("获取视频信息错误");
                PostCommunityPresenter.access$getMRootView$p(PostCommunityPresenter.this).hiddenLoading();
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onInfo(@Nullable VideoInfo videoInfo) {
                ObservableEmitter observableEmitter2 = observableEmitter;
                Intrinsics.checkNotNull(videoInfo);
                observableEmitter2.onNext(videoInfo);
            }
        });
    }
}
