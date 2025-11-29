package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.net.Uri;
import com.common.use.util.EncryptUtils;
import com.facebook.common.util.UriUtil;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.community.app.service.CommunityModelServiceImpl;
import com.seven.movie.community.mvp.contract.PostCommunityContract$Model;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J \u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002J\u0010\u00102\u001a\u00020,2\u0006\u00103\u001a\u000204H\u0014J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J.\u00107\u001a\u00020,2\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<J$\u0010>\u001a\u00020,2\u0006\u00108\u001a\u00020.2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020!0@2\u0006\u0010;\u001a\u00020<J\u0018\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020<H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%¨\u0006E"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/PostCommunityPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$Model;", "Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/PostCommunityContract$Model;Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;)V", "communityModelService", "Lcom/seven/movie/community/app/service/CommunityModelServiceImpl;", "defaultSelectedTagIds", "", "getDefaultSelectedTagIds", "()[I", "setDefaultSelectedTagIds", "([I)V", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedia", "()Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setPhoneMedia", "(Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;)V", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "getPostFiles", "()Ljava/util/List;", "setPostFiles", "(Ljava/util/List;)V", "tags", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "getTags", "setTags", "type", "", "getType", "()I", "setType", "(I)V", "uploadMinioService", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "viewType", "getViewType", "setViewType", "getVideoInfo", "", "moviePath", "", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPostData", "initTag", "sendApplyMovie", "content", "money", "movieTimeStatus", "agreeNotice", "", "uploadTask", "sendPost", "tagIndexs", "", "setVideoInfo", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "isPostContent", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityPresenter extends HLWBasePresenter<PostCommunityContract$Model, PostCommunityContract$View> {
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

    @Inject
    public PostCommunityPresenter(@NotNull PostCommunityContract$Model postCommunityContract$Model, @NotNull PostCommunityContract$View postCommunityContract$View) {
        Intrinsics.checkNotNullParameter(postCommunityContract$Model, "model");
        Intrinsics.checkNotNullParameter(postCommunityContract$View, "rootView");
        super(postCommunityContract$Model, postCommunityContract$View);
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

    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        initPostData();
        initTag();
        this.defaultSelectedTagIds = intent.getIntArrayExtra(CommunityComponent.ARGS_COMMUNITY_POST_TAG_IDS);
        boolean z = false;
        this.type = intent.getIntExtra(CommunityComponent.ARGS_COMMUNITY_POST_TYPE, 0);
        PostCommunityContract$View postCommunityContract$View = (PostCommunityContract$View) this.mRootView;
        if (this.type == 0) {
            z = true;
        }
        postCommunityContract$View.setTypeBtn(z);
        if (this.type == 2) {
            ((PostCommunityContract$View) this.mRootView).setApplyMovieStatus();
        }
    }

    private final void initPostData() {
        this.uploadMinioService = (UploadMinioService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_INFO_SERVICE);
        ((PostCommunityContract$View) this.mRootView).showLoadingView();
        UploadMinioService uploadMinioService = this.uploadMinioService;
        if (uploadMinioService != null) {
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            uploadMinioService.getPostsUploadMinioToken(composeNoLoading, new PostCommunityPresenter$initPostData$1(this));
        }
    }

    private final void initTag() {
        this.communityModelService = new CommunityModelServiceImpl();
        CommunityModelServiceImpl communityModelServiceImpl = this.communityModelService;
        if (communityModelServiceImpl != null) {
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            communityModelServiceImpl.queryAllTag(composeNoLoading, new PostCommunityPresenter$initTag$1(this));
        }
    }

    public final void sendPost(@NotNull String str, @NotNull Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        Intrinsics.checkNotNullParameter(set, "tagIndexs");
        this.postFiles = ((PostCommunityContract$View) this.mRootView).getPostfile();
        if ((str.length() == 0 ? 1 : null) != null) {
            ((PostCommunityContract$View) this.mRootView).showMessage("请输入文字");
            return;
        }
        Object obj;
        String str2;
        List list;
        Collection collection = this.postFiles;
        if (collection != null) {
            if (!collection.isEmpty()) {
                obj = null;
                str2 = "请选择上传附件";
                if (obj == null) {
                    ((PostCommunityContract$View) this.mRootView).showMessage(str2);
                }
                int intValue;
                list = this.postFiles;
                if (list != null && list.size() == 1) {
                    list = this.postFiles;
                    PostFile postFile = list == null ? (PostFile) list.get(0) : null;
                    if (postFile != null && postFile.getViewType() == 0) {
                        ((PostCommunityContract$View) this.mRootView).showMessage(str2);
                        return;
                    }
                }
                list = new ArrayList();
                if ((set.isEmpty() ^ 1) != 0) {
                    for (Number intValue2 : set) {
                        intValue = intValue2.intValue();
                        List list2 = this.tags;
                        TagRep tagRep = list2 != null ? (TagRep) list2.get(intValue) : null;
                        list.add(Integer.valueOf(tagRep != null ? tagRep.getId() : 0));
                    }
                }
                set = new ObjectRef();
                set.element = new PostContent();
                PostContent postContent = (PostContent) set.element;
                str2 = EncryptUtils.encryptMD5ToString(String.valueOf(System.currentTimeMillis()));
                Intrinsics.checkNotNullExpressionValue(str2, "EncryptUtils.encryptMD5T…tTimeMillis().toString())");
                postContent.setSn(str2);
                ((PostContent) set.element).setPostsContent(str);
                ((PostContent) set.element).setTagIds(list);
                str = new ArrayList();
                Iterable<PostFile> iterable = this.postFiles;
                if (iterable != null) {
                    for (PostFile postFile2 : iterable) {
                        intValue = (postFile2 != null ? Integer.valueOf(postFile2.getViewType()) : null).intValue();
                        if (intValue == 1) {
                            Object realPathFromURI;
                            if (VideoPathUtils.isContent(postFile2.getFilePath())) {
                                AppManager appManager = AppManager.getAppManager();
                                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                                realPathFromURI = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(postFile2.getFilePath()));
                            } else {
                                realPathFromURI = postFile2.getFilePath();
                            }
                            Intrinsics.checkNotNullExpressionValue(realPathFromURI, "path");
                            str.add(realPathFromURI);
                        } else if (intValue == 2) {
                            ((PostContent) set.element).setCoverImg(postFile2 != null ? postFile2.getCoverVideoPath() : null);
                            ((PostContent) set.element).setVodPath(postFile2 != null ? postFile2.getFilePath() : null);
                        }
                    }
                }
                ((PostContent) set.element).setImgs(str);
                if (z) {
                    ((PostCommunityContract$View) this.mRootView).showLoadingView();
                    str = this.communityModelService;
                    if (str != null) {
                        str.checkPostsUser(new PostCommunityPresenter$sendPost$2(this, set));
                    }
                    return;
                }
                ((PostCommunityContract$View) this.mRootView).showMessage("请先阅读并同意\"发帖须知\"");
                return;
            }
        }
        obj = 1;
        str2 = "请选择上传附件";
        if (obj == null) {
            list = this.postFiles;
            list = this.postFiles;
            if (list == null) {
            }
            ((PostCommunityContract$View) this.mRootView).showMessage(str2);
            return;
        }
        ((PostCommunityContract$View) this.mRootView).showMessage(str2);
    }

    public final void sendApplyMovie(@NotNull String str, @NotNull String str2, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        Intrinsics.checkNotNullParameter(str2, "money");
        this.postFiles = ((PostCommunityContract$View) this.mRootView).getPostfile();
        if ((str.length() == 0 ? 1 : null) != null) {
            ((PostCommunityContract$View) this.mRootView).showMessage("请输入文字");
            return;
        }
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        int askVideoMaxPrice = sessionBrand != null ? sessionBrand.getAskVideoMaxPrice() : 0;
        int askVideoMinPrice = sessionBrand != null ? sessionBrand.getAskVideoMinPrice() : 0;
        str2 = MoneyUtils.getRealMoney(str2);
        if (str2 >= askVideoMinPrice) {
            if (str2 <= askVideoMaxPrice) {
                FindMyWalletp findMyWalletInfo = MoneyDataHelper.getFindMyWalletInfo();
                Intrinsics.checkNotNullExpressionValue(findMyWalletInfo, "MoneyDataHelper.getFindMyWalletInfo()");
                if (findMyWalletInfo.getBalance() < ((double) str2)) {
                    ((PostCommunityContract$View) this.mRootView).showMessage("余额不足");
                    return;
                } else if (i == -1) {
                    ((PostCommunityContract$View) this.mRootView).showMessage("请选择到期时限");
                    return;
                } else {
                    Object obj;
                    String str3;
                    List list;
                    PostFile postFile;
                    Collection collection = this.postFiles;
                    if (collection != null) {
                        if (!collection.isEmpty()) {
                            obj = null;
                            str3 = "请选择上传附件";
                            if (obj == null) {
                                ((PostCommunityContract$View) this.mRootView).showMessage(str3);
                                return;
                            }
                            list = this.postFiles;
                            if (list != null && list.size() == 1) {
                                list = this.postFiles;
                                postFile = list == null ? (PostFile) list.get(0) : null;
                                if (postFile != null && postFile.getViewType() == 0) {
                                    ((PostCommunityContract$View) this.mRootView).showMessage(str3);
                                    return;
                                }
                            }
                            String str4 = "请先阅读并同意\"发帖须知\"";
                            if (!z) {
                                ((PostCommunityContract$View) this.mRootView).showMessage(str4);
                                return;
                            } else if (z2) {
                                z2 = new ObjectRef();
                                z2.element = new PostContent();
                                ((PostContent) z2.element).setAskContent(str);
                                str = new ArrayList();
                                ((PostContent) z2.element).setBounty(str2 * 100);
                                ((PostContent) z2.element).setEndDay(i);
                                String<PostFile> str5 = this.postFiles;
                                if (str5 != null) {
                                    for (PostFile postFile2 : str5) {
                                        int intValue = (postFile2 != null ? Integer.valueOf(postFile2.getViewType()) : null).intValue();
                                        if (intValue == 1) {
                                            if (VideoPathUtils.isContent(postFile2.getFilePath())) {
                                                AppManager appManager = AppManager.getAppManager();
                                                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                                                i = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(postFile2.getFilePath()));
                                            } else {
                                                i = postFile2.getFilePath();
                                            }
                                            Intrinsics.checkNotNullExpressionValue(i, "path");
                                            str.add(i);
                                        } else if (intValue == 2) {
                                            ((PostContent) z2.element).setCoverImg(postFile2 != null ? postFile2.getCoverVideoPath() : null);
                                            ((PostContent) z2.element).setVodPath(postFile2 != null ? postFile2.getFilePath() : 0);
                                        }
                                    }
                                }
                                ((PostContent) z2.element).setImgs(str);
                                if (z) {
                                    ((PostCommunityContract$View) this.mRootView).showLoadingView();
                                    str = this.communityModelService;
                                    if (str != null) {
                                        str.checkPostsUser(new PostCommunityPresenter$sendApplyMovie$2(this, z2));
                                    }
                                    return;
                                }
                                ((PostCommunityContract$View) this.mRootView).showMessage(str4);
                                return;
                            } else {
                                ((PostCommunityContract$View) this.mRootView).showMessage("当前已有任务正在上传，请稍后尝试");
                                return;
                            }
                        }
                    }
                    obj = 1;
                    str3 = "请选择上传附件";
                    if (obj == null) {
                        list = this.postFiles;
                        list = this.postFiles;
                        if (list == null) {
                        }
                        ((PostCommunityContract$View) this.mRootView).showMessage(str3);
                        return;
                    }
                    ((PostCommunityContract$View) this.mRootView).showMessage(str3);
                    return;
                }
            }
        }
        ((PostCommunityContract$View) this.mRootView).showMessage("求片金額不符");
    }

    private final void setVideoInfo(PostContent postContent, boolean z) {
        Observable.create(new PostCommunityPresenter$setVideoInfo$1(this, postContent)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new PostCommunityPresenter$setVideoInfo$2(this, postContent, z), new PostCommunityPresenter$setVideoInfo$3(this));
    }

    private final void getVideoInfo(String str, ObservableEmitter<VideoInfo> observableEmitter) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new PostCommunityPresenter$getVideoInfo$1(this, observableEmitter));
    }
}
