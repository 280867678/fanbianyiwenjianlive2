package com.seven.movie.commonservice.community.bean.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bc\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001BÅ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010#\u001a\u00020$¢\u0006\u0002\u0010%J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010/J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0011\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001cHÂ\u0003J\u0010\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010v\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010y\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010/J\t\u0010{\u001a\u00020$HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003JÜ\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010#\u001a\u00020$HÆ\u0001¢\u0006\u0003\u0010\u0001J\n\u0010\u0001\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0001\u001a\u00020$2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001HÖ\u0003J\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0015J\n\u0010\u0001\u001a\u00020\u0003HÖ\u0001J\u0007\u0010\u0001\u001a\u00020$J\u0007\u0010\u0001\u001a\u00020$J\u0017\u0010\u0001\u001a\u00030\u00012\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\n\u0010\u0001\u001a\u00020\tHÖ\u0001J\u001e\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010!\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010+\"\u0004\b4\u0010-R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010'\"\u0004\b6\u0010)R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010+\"\u0004\b8\u0010-R\u001a\u0010#\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u00109\"\u0004\b:\u0010;R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b\u001d\u0010/\"\u0004\b<\u00101R\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010+\"\u0004\b@\u0010-R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010+\"\u0004\bD\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010+\"\u0004\bF\u0010-R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010'\"\u0004\bH\u0010)R\u001c\u0010\f\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010+\"\u0004\bL\u0010-R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010'\"\u0004\bN\u0010)R\u001e\u0010 \u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\bO\u0010/\"\u0004\bP\u00101R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010+\"\u0004\bR\u0010-R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010'\"\u0004\bX\u0010)R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010)R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010+\"\u0004\b\\\u0010-R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\ba\u0010/\"\u0004\bb\u00101R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\bc\u0010/\"\u0004\bd\u00101R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010+\"\u0004\bf\u0010-¨\u0006\u0001"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "Landroid/os/Parcelable;", "id", "", "upId", "postsType", "postsMsgType", "brandId", "postsTitle", "", "postsLess", "lessFlag", "postsPath", "postsAddr", "coverImg", "vodPath", "duration", "videoPayNum", "topNum", "tagIds", "tagList", "", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "imgSet", "upTime", "userVo", "Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "communityData", "", "isLike", "postAdKey", "m3u8Format", "rotate", "extraInfo", "vodId", "isApplyMovie", "", "(IIIIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Z)V", "getBrandId", "()I", "setBrandId", "(I)V", "getCoverImg", "()Ljava/lang/String;", "setCoverImg", "(Ljava/lang/String;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getExtraInfo", "setExtraInfo", "getId", "setId", "getImgSet", "setImgSet", "()Z", "setApplyMovie", "(Z)V", "setLike", "getLessFlag", "setLessFlag", "getM3u8Format", "setM3u8Format", "getPostAdKey", "setPostAdKey", "getPostsAddr", "setPostsAddr", "getPostsLess", "setPostsLess", "getPostsMsgType", "setPostsMsgType", "getPostsPath", "setPostsPath", "getPostsTitle", "setPostsTitle", "getPostsType", "setPostsType", "getRotate", "setRotate", "getTagIds", "setTagIds", "getTagList", "()Ljava/util/List;", "setTagList", "(Ljava/util/List;)V", "getTopNum", "setTopNum", "getUpId", "setUpId", "getUpTime", "setUpTime", "getUserVo", "()Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;", "setUserVo", "(Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;)V", "getVideoPayNum", "setVideoPayNum", "getVodId", "setVodId", "getVodPath", "setVodPath", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIIIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/seven/movie/commonservice/community/bean/rep/UserInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "describeContents", "equals", "other", "", "getCommunityData", "getImageList", "hashCode", "isAuthor", "isVideo", "setCommunityData", "", "list", "toString", "writeToParcel", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class PageResponse implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    public static final Companion Companion = new Companion();
    public static final int MSG_TYPE_SHARE_LONG_VIDEO = 3;
    public static final int MSG_TYPE_SHARE_SHORT_VIDEO = 4;
    public static final int MSG_TYPE_TEXT = 0;
    public static final int MSG_TYPE_TEXT_IMAGE = 1;
    public static final int MSG_TYPE_TEXT_VIDEO = 2;
    public static final int POSTS_TYPE_STORY = 1;
    public static final int POSTS_TYPE_TEXT = 0;
    private int brandId;
    private List<Integer> communityData;
    @Nullable
    private String coverImg;
    @Nullable
    private Integer duration;
    @Nullable
    private String extraInfo;
    private int id;
    @Nullable
    private String imgSet;
    private boolean isApplyMovie;
    @Nullable
    private Integer isLike;
    private int lessFlag;
    @Nullable
    private String m3u8Format;
    @Nullable
    private String postAdKey;
    @Nullable
    private String postsAddr;
    @Nullable
    private String postsLess;
    private int postsMsgType;
    @Nullable
    private String postsPath;
    @Nullable
    private String postsTitle;
    private int postsType;
    @Nullable
    private Integer rotate;
    @Nullable
    private String tagIds;
    @Nullable
    private List<TagDto> tagList;
    private int topNum;
    private int upId;
    @Nullable
    private String upTime;
    @Nullable
    private UserInfo userVo;
    @Nullable
    private Integer videoPayNum;
    @Nullable
    private Integer vodId;
    @Nullable
    private String vodPath;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/rep/PageResponse$Companion;", "", "()V", "MSG_TYPE_SHARE_LONG_VIDEO", "", "MSG_TYPE_SHARE_SHORT_VIDEO", "MSG_TYPE_TEXT", "MSG_TYPE_TEXT_IMAGE", "MSG_TYPE_TEXT_VIDEO", "POSTS_TYPE_STORY", "POSTS_TYPE_TEXT", "CommonService_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            int readInt;
            String str;
            ArrayList arrayList;
            ArrayList arrayList2;
            Parcel parcel2 = parcel;
            Intrinsics.checkNotNullParameter(parcel2, "in");
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            int readInt5 = parcel.readInt();
            int readInt6 = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt7 = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            Integer valueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            int readInt8 = parcel.readInt();
            String readString7 = parcel.readString();
            if (parcel.readInt() != 0) {
                readInt = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt);
                while (true) {
                    str = readString6;
                    if (readInt == 0) {
                        break;
                    }
                    arrayList3.add((TagDto) TagDto.CREATOR.createFromParcel(parcel2));
                    readInt--;
                    readString6 = str;
                }
                arrayList = arrayList3;
            } else {
                str = readString6;
                arrayList = null;
            }
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            UserInfo userInfo = parcel.readInt() != 0 ? (UserInfo) UserInfo.CREATOR.createFromParcel(parcel2) : null;
            if (parcel.readInt() != 0) {
                readInt = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList4.add(Integer.valueOf(parcel.readInt()));
                    readInt--;
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            return new PageResponse(readInt2, readInt3, readInt4, readInt5, readInt6, readString, readString2, readInt7, readString3, readString4, readString5, str, valueOf, valueOf2, readInt8, readString7, arrayList, readString8, readString9, userInfo, arrayList2, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new PageResponse[i];
        }
    }

    private final List<Integer> component21() {
        return this.communityData;
    }

    public static /* synthetic */ PageResponse copy$default(PageResponse pageResponse, int i, int i2, int i3, int i4, int i5, String str, String str2, int i6, String str3, String str4, String str5, String str6, Integer num, Integer num2, int i7, String str7, List list, String str8, String str9, UserInfo userInfo, List list2, Integer num3, String str10, String str11, Integer num4, String str12, Integer num5, boolean z, int i8, Object obj) {
        PageResponse pageResponse2 = pageResponse;
        int i9 = i8;
        return pageResponse.copy((i9 & 1) != 0 ? pageResponse2.id : i, (i9 & 2) != 0 ? pageResponse2.upId : i2, (i9 & 4) != 0 ? pageResponse2.postsType : i3, (i9 & 8) != 0 ? pageResponse2.postsMsgType : i4, (i9 & 16) != 0 ? pageResponse2.brandId : i5, (i9 & 32) != 0 ? pageResponse2.postsTitle : str, (i9 & 64) != 0 ? pageResponse2.postsLess : str2, (i9 & 128) != 0 ? pageResponse2.lessFlag : i6, (i9 & 256) != 0 ? pageResponse2.postsPath : str3, (i9 & 512) != 0 ? pageResponse2.postsAddr : str4, (i9 & 1024) != 0 ? pageResponse2.coverImg : str5, (i9 & 2048) != 0 ? pageResponse2.vodPath : str6, (i9 & 4096) != 0 ? pageResponse2.duration : num, (i9 & 8192) != 0 ? pageResponse2.videoPayNum : num2, (i9 & 16384) != 0 ? pageResponse2.topNum : i7, (i9 & 32768) != 0 ? pageResponse2.tagIds : str7, (i9 & 65536) != 0 ? pageResponse2.tagList : list, (i9 & 131072) != 0 ? pageResponse2.imgSet : str8, (i9 & 262144) != 0 ? pageResponse2.upTime : str9, (i9 & 524288) != 0 ? pageResponse2.userVo : userInfo, (i9 & 1048576) != 0 ? pageResponse2.communityData : list2, (i9 & 2097152) != 0 ? pageResponse2.isLike : num3, (i9 & 4194304) != 0 ? pageResponse2.postAdKey : str10, (i9 & 8388608) != 0 ? pageResponse2.m3u8Format : str11, (i9 & 16777216) != 0 ? pageResponse2.rotate : num4, (i9 & BasePopupFlag.AS_WIDTH_AS_ANCHOR) != 0 ? pageResponse2.extraInfo : str12, (i9 & BasePopupFlag.AS_HEIGHT_AS_ANCHOR) != 0 ? pageResponse2.vodId : num5, (i9 & BasePopupFlag.TOUCHABLE) != 0 ? pageResponse2.isApplyMovie : z);
    }

    public final int component1() {
        return this.id;
    }

    @Nullable
    public final String component10() {
        return this.postsAddr;
    }

    @Nullable
    public final String component11() {
        return this.coverImg;
    }

    @Nullable
    public final String component12() {
        return this.vodPath;
    }

    @Nullable
    public final Integer component13() {
        return this.duration;
    }

    @Nullable
    public final Integer component14() {
        return this.videoPayNum;
    }

    public final int component15() {
        return this.topNum;
    }

    @Nullable
    public final String component16() {
        return this.tagIds;
    }

    @Nullable
    public final List<TagDto> component17() {
        return this.tagList;
    }

    @Nullable
    public final String component18() {
        return this.imgSet;
    }

    @Nullable
    public final String component19() {
        return this.upTime;
    }

    public final int component2() {
        return this.upId;
    }

    @Nullable
    public final UserInfo component20() {
        return this.userVo;
    }

    @Nullable
    public final Integer component22() {
        return this.isLike;
    }

    @Nullable
    public final String component23() {
        return this.postAdKey;
    }

    @Nullable
    public final String component24() {
        return this.m3u8Format;
    }

    @Nullable
    public final Integer component25() {
        return this.rotate;
    }

    @Nullable
    public final String component26() {
        return this.extraInfo;
    }

    @Nullable
    public final Integer component27() {
        return this.vodId;
    }

    public final boolean component28() {
        return this.isApplyMovie;
    }

    public final int component3() {
        return this.postsType;
    }

    public final int component4() {
        return this.postsMsgType;
    }

    public final int component5() {
        return this.brandId;
    }

    @Nullable
    public final String component6() {
        return this.postsTitle;
    }

    @Nullable
    public final String component7() {
        return this.postsLess;
    }

    public final int component8() {
        return this.lessFlag;
    }

    @Nullable
    public final String component9() {
        return this.postsPath;
    }

    @NotNull
    public final PageResponse copy(int i, int i2, int i3, int i4, int i5, @Nullable String str, @Nullable String str2, int i6, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable Integer num2, int i7, @Nullable String str7, @Nullable List<TagDto> list, @Nullable String str8, @Nullable String str9, @Nullable UserInfo userInfo, @Nullable List<Integer> list2, @Nullable Integer num3, @Nullable String str10, @Nullable String str11, @Nullable Integer num4, @Nullable String str12, @Nullable Integer num5, boolean z) {
        return new PageResponse(i, i2, i3, i4, i5, str, str2, i6, str3, str4, str5, str6, num, num2, i7, str7, list, str8, str9, userInfo, list2, num3, str10, str11, num4, str12, num5, z);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof PageResponse) {
                PageResponse pageResponse = (PageResponse) obj;
                if (this.id == pageResponse.id && this.upId == pageResponse.upId && this.postsType == pageResponse.postsType && this.postsMsgType == pageResponse.postsMsgType && this.brandId == pageResponse.brandId && Intrinsics.areEqual(this.postsTitle, pageResponse.postsTitle) && Intrinsics.areEqual(this.postsLess, pageResponse.postsLess) && this.lessFlag == pageResponse.lessFlag && Intrinsics.areEqual(this.postsPath, pageResponse.postsPath) && Intrinsics.areEqual(this.postsAddr, pageResponse.postsAddr) && Intrinsics.areEqual(this.coverImg, pageResponse.coverImg) && Intrinsics.areEqual(this.vodPath, pageResponse.vodPath) && Intrinsics.areEqual(this.duration, pageResponse.duration) && Intrinsics.areEqual(this.videoPayNum, pageResponse.videoPayNum) && this.topNum == pageResponse.topNum && Intrinsics.areEqual(this.tagIds, pageResponse.tagIds) && Intrinsics.areEqual(this.tagList, pageResponse.tagList) && Intrinsics.areEqual(this.imgSet, pageResponse.imgSet) && Intrinsics.areEqual(this.upTime, pageResponse.upTime) && Intrinsics.areEqual(this.userVo, pageResponse.userVo) && Intrinsics.areEqual(this.communityData, pageResponse.communityData) && Intrinsics.areEqual(this.isLike, pageResponse.isLike) && Intrinsics.areEqual(this.postAdKey, pageResponse.postAdKey) && Intrinsics.areEqual(this.m3u8Format, pageResponse.m3u8Format) && Intrinsics.areEqual(this.rotate, pageResponse.rotate) && Intrinsics.areEqual(this.extraInfo, pageResponse.extraInfo) && Intrinsics.areEqual(this.vodId, pageResponse.vodId) && this.isApplyMovie == pageResponse.isApplyMovie) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((((((((this.id * 31) + this.upId) * 31) + this.postsType) * 31) + this.postsMsgType) * 31) + this.brandId) * 31;
        String str = this.postsTitle;
        int i2 = 0;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.postsLess;
        i = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.lessFlag) * 31;
        str = this.postsPath;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.postsAddr;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.coverImg;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.vodPath;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.duration;
        i = (i + (num != null ? num.hashCode() : 0)) * 31;
        num = this.videoPayNum;
        i = (((i + (num != null ? num.hashCode() : 0)) * 31) + this.topNum) * 31;
        str = this.tagIds;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.tagList;
        i = (i + (list != null ? list.hashCode() : 0)) * 31;
        str = this.imgSet;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.upTime;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        UserInfo userInfo = this.userVo;
        i = (i + (userInfo != null ? userInfo.hashCode() : 0)) * 31;
        list = this.communityData;
        i = (i + (list != null ? list.hashCode() : 0)) * 31;
        num = this.isLike;
        i = (i + (num != null ? num.hashCode() : 0)) * 31;
        str = this.postAdKey;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.m3u8Format;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        num = this.rotate;
        i = (i + (num != null ? num.hashCode() : 0)) * 31;
        str = this.extraInfo;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        num = this.vodId;
        if (num != null) {
            i2 = num.hashCode();
        }
        i = (i + i2) * 31;
        int i3 = this.isApplyMovie;
        if (i3 != 0) {
            i3 = 1;
        }
        return i + i3;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PageResponse(id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", upId=");
        stringBuilder.append(this.upId);
        stringBuilder.append(", postsType=");
        stringBuilder.append(this.postsType);
        stringBuilder.append(", postsMsgType=");
        stringBuilder.append(this.postsMsgType);
        stringBuilder.append(", brandId=");
        stringBuilder.append(this.brandId);
        stringBuilder.append(", postsTitle=");
        stringBuilder.append(this.postsTitle);
        stringBuilder.append(", postsLess=");
        stringBuilder.append(this.postsLess);
        stringBuilder.append(", lessFlag=");
        stringBuilder.append(this.lessFlag);
        stringBuilder.append(", postsPath=");
        stringBuilder.append(this.postsPath);
        stringBuilder.append(", postsAddr=");
        stringBuilder.append(this.postsAddr);
        stringBuilder.append(", coverImg=");
        stringBuilder.append(this.coverImg);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", videoPayNum=");
        stringBuilder.append(this.videoPayNum);
        stringBuilder.append(", topNum=");
        stringBuilder.append(this.topNum);
        stringBuilder.append(", tagIds=");
        stringBuilder.append(this.tagIds);
        stringBuilder.append(", tagList=");
        stringBuilder.append(this.tagList);
        stringBuilder.append(", imgSet=");
        stringBuilder.append(this.imgSet);
        stringBuilder.append(", upTime=");
        stringBuilder.append(this.upTime);
        stringBuilder.append(", userVo=");
        stringBuilder.append(this.userVo);
        stringBuilder.append(", communityData=");
        stringBuilder.append(this.communityData);
        stringBuilder.append(", isLike=");
        stringBuilder.append(this.isLike);
        stringBuilder.append(", postAdKey=");
        stringBuilder.append(this.postAdKey);
        stringBuilder.append(", m3u8Format=");
        stringBuilder.append(this.m3u8Format);
        stringBuilder.append(", rotate=");
        stringBuilder.append(this.rotate);
        stringBuilder.append(", extraInfo=");
        stringBuilder.append(this.extraInfo);
        stringBuilder.append(", vodId=");
        stringBuilder.append(this.vodId);
        stringBuilder.append(", isApplyMovie=");
        stringBuilder.append(this.isApplyMovie);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeInt(this.upId);
        parcel.writeInt(this.postsType);
        parcel.writeInt(this.postsMsgType);
        parcel.writeInt(this.brandId);
        parcel.writeString(this.postsTitle);
        parcel.writeString(this.postsLess);
        parcel.writeInt(this.lessFlag);
        parcel.writeString(this.postsPath);
        parcel.writeString(this.postsAddr);
        parcel.writeString(this.coverImg);
        parcel.writeString(this.vodPath);
        Integer num = this.duration;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.videoPayNum;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.topNum);
        parcel.writeString(this.tagIds);
        Collection<TagDto> collection = this.tagList;
        if (collection != null) {
            parcel.writeInt(1);
            parcel.writeInt(collection.size());
            for (TagDto writeToParcel : collection) {
                writeToParcel.writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.imgSet);
        parcel.writeString(this.upTime);
        Parcelable parcelable = this.userVo;
        if (parcelable != null) {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        Collection<Integer> collection2 = this.communityData;
        if (collection2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(collection2.size());
            for (Integer intValue : collection2) {
                parcel.writeInt(intValue.intValue());
            }
        } else {
            parcel.writeInt(0);
        }
        num = this.isLike;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.postAdKey);
        parcel.writeString(this.m3u8Format);
        num = this.rotate;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.extraInfo);
        num = this.vodId;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.isApplyMovie);
    }

    public PageResponse(int i, int i2, int i3, int i4, int i5, @Nullable String str, @Nullable String str2, int i6, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable Integer num2, int i7, @Nullable String str7, @Nullable List<TagDto> list, @Nullable String str8, @Nullable String str9, @Nullable UserInfo userInfo, @Nullable List<Integer> list2, @Nullable Integer num3, @Nullable String str10, @Nullable String str11, @Nullable Integer num4, @Nullable String str12, @Nullable Integer num5, boolean z) {
        this.id = i;
        this.upId = i2;
        this.postsType = i3;
        this.postsMsgType = i4;
        this.brandId = i5;
        this.postsTitle = str;
        this.postsLess = str2;
        this.lessFlag = i6;
        this.postsPath = str3;
        this.postsAddr = str4;
        this.coverImg = str5;
        this.vodPath = str6;
        this.duration = num;
        this.videoPayNum = num2;
        this.topNum = i7;
        this.tagIds = str7;
        this.tagList = list;
        this.imgSet = str8;
        this.upTime = str9;
        this.userVo = userInfo;
        this.communityData = list2;
        this.isLike = num3;
        this.postAdKey = str10;
        this.m3u8Format = str11;
        this.rotate = num4;
        this.extraInfo = str12;
        this.vodId = num5;
        this.isApplyMovie = z;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    public final int getPostsType() {
        return this.postsType;
    }

    public final void setPostsType(int i) {
        this.postsType = i;
    }

    public final int getPostsMsgType() {
        return this.postsMsgType;
    }

    public final void setPostsMsgType(int i) {
        this.postsMsgType = i;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @Nullable
    public final String getPostsTitle() {
        return this.postsTitle;
    }

    public final void setPostsTitle(@Nullable String str) {
        this.postsTitle = str;
    }

    @Nullable
    public final String getPostsLess() {
        return this.postsLess;
    }

    public final void setPostsLess(@Nullable String str) {
        this.postsLess = str;
    }

    public final int getLessFlag() {
        return this.lessFlag;
    }

    public final void setLessFlag(int i) {
        this.lessFlag = i;
    }

    @Nullable
    public final String getPostsPath() {
        return this.postsPath;
    }

    public final void setPostsPath(@Nullable String str) {
        this.postsPath = str;
    }

    @Nullable
    public final String getPostsAddr() {
        return this.postsAddr;
    }

    public final void setPostsAddr(@Nullable String str) {
        this.postsAddr = str;
    }

    @Nullable
    public final String getCoverImg() {
        return this.coverImg;
    }

    public final void setCoverImg(@Nullable String str) {
        this.coverImg = str;
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final Integer getVideoPayNum() {
        return this.videoPayNum;
    }

    public final void setVideoPayNum(@Nullable Integer num) {
        this.videoPayNum = num;
    }

    public final int getTopNum() {
        return this.topNum;
    }

    public final void setTopNum(int i) {
        this.topNum = i;
    }

    @Nullable
    public final String getTagIds() {
        return this.tagIds;
    }

    public final void setTagIds(@Nullable String str) {
        this.tagIds = str;
    }

    @Nullable
    public final List<TagDto> getTagList() {
        return this.tagList;
    }

    public final void setTagList(@Nullable List<TagDto> list) {
        this.tagList = list;
    }

    @Nullable
    public final String getImgSet() {
        return this.imgSet;
    }

    public final void setImgSet(@Nullable String str) {
        this.imgSet = str;
    }

    @Nullable
    public final String getUpTime() {
        return this.upTime;
    }

    public final void setUpTime(@Nullable String str) {
        this.upTime = str;
    }

    @Nullable
    public final UserInfo getUserVo() {
        return this.userVo;
    }

    public final void setUserVo(@Nullable UserInfo userInfo) {
        this.userVo = userInfo;
    }

    @Nullable
    public final Integer isLike() {
        return this.isLike;
    }

    public final void setLike(@Nullable Integer num) {
        this.isLike = num;
    }

    @Nullable
    public final String getPostAdKey() {
        return this.postAdKey;
    }

    public final void setPostAdKey(@Nullable String str) {
        this.postAdKey = str;
    }

    @Nullable
    public final String getM3u8Format() {
        return this.m3u8Format;
    }

    public final void setM3u8Format(@Nullable String str) {
        this.m3u8Format = str;
    }

    @Nullable
    public final Integer getRotate() {
        return this.rotate;
    }

    public final void setRotate(@Nullable Integer num) {
        this.rotate = num;
    }

    @Nullable
    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final void setExtraInfo(@Nullable String str) {
        this.extraInfo = str;
    }

    @Nullable
    public final Integer getVodId() {
        return this.vodId;
    }

    public final void setVodId(@Nullable Integer num) {
        this.vodId = num;
    }

    public /* synthetic */ PageResponse(int i, int i2, int i3, int i4, int i5, String str, String str2, int i6, String str3, String str4, String str5, String str6, Integer num, Integer num2, int i7, String str7, List list, String str8, String str9, UserInfo userInfo, List list2, Integer num3, String str10, String str11, Integer num4, String str12, Integer num5, boolean z, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        int i9 = i8;
        this(i, i2, i3, i4, i5, (i9 & 32) != 0 ? null : str, (i9 & 64) != 0 ? null : str2, (i9 & 128) != 0 ? 1 : i6, (i9 & 256) != 0 ? null : str3, (i9 & 512) != 0 ? null : str4, (i9 & 1024) != 0 ? null : str5, (i9 & 2048) != 0 ? null : str6, (i9 & 4096) != 0 ? null : num, (i9 & 8192) != 0 ? null : num2, i7, (32768 & i9) != 0 ? null : str7, (65536 & i9) != 0 ? null : list, (131072 & i9) != 0 ? null : str8, (262144 & i9) != 0 ? null : str9, (524288 & i9) != 0 ? null : userInfo, (1048576 & i9) != 0 ? null : list2, (2097152 & i9) != 0 ? null : num3, (4194304 & i9) != 0 ? null : str10, (8388608 & i9) != 0 ? null : str11, (16777216 & i9) != 0 ? null : num4, (BasePopupFlag.AS_WIDTH_AS_ANCHOR & i9) != 0 ? null : str12, (BasePopupFlag.AS_HEIGHT_AS_ANCHOR & i9) != 0 ? null : num5, (i9 & BasePopupFlag.TOUCHABLE) != 0 ? false : z);
    }

    public final boolean isApplyMovie() {
        return this.isApplyMovie;
    }

    public final void setApplyMovie(boolean z) {
        this.isApplyMovie = z;
    }

    @NotNull
    public final List<String> getImageList() {
        Object obj;
        CharSequence charSequence = this.imgSet;
        if (charSequence != null) {
            if (charSequence.length() != 0) {
                obj = null;
                if (obj != null) {
                    return new ArrayList();
                }
                try {
                    obj = GsonUtils.fromJson(this.imgSet, new PageResponse$getImageList$1().getType());
                    Intrinsics.checkNotNullExpressionValue(obj, "GsonUtils.fromJson<List<…<List<String>>() {}.type)");
                    return (List) obj;
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ArrayList();
                }
            }
        }
        obj = 1;
        if (obj != null) {
            return new ArrayList();
        }
        obj = GsonUtils.fromJson(this.imgSet, new PageResponse$getImageList$1().getType());
        Intrinsics.checkNotNullExpressionValue(obj, "GsonUtils.fromJson<List<…<List<String>>() {}.type)");
        return (List) obj;
    }

    public final void setCommunityData(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.communityData = list;
    }

    @NotNull
    public final List<Integer> getCommunityData() {
        Object obj;
        Object obj2 = this.communityData;
        Integer valueOf = Integer.valueOf(0);
        if (obj2 != null) {
            if (!obj2.isEmpty()) {
                obj = null;
                if (obj == null) {
                    this.communityData = CollectionsKt.mutableListOf(new Integer[]{valueOf, valueOf, valueOf, valueOf});
                    List<Integer> list = this.communityData;
                    Intrinsics.checkNotNull(list);
                    return list;
                }
                Intrinsics.checkNotNull(obj2);
                return obj2;
            }
        }
        obj = 1;
        if (obj == null) {
            Intrinsics.checkNotNull(obj2);
            return obj2;
        }
        this.communityData = CollectionsKt.mutableListOf(new Integer[]{valueOf, valueOf, valueOf, valueOf});
        List<Integer> list2 = this.communityData;
        Intrinsics.checkNotNull(list2);
        return list2;
    }

    public final boolean isAuthor() {
        int i = this.upId;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        return i == iSessionUser.getUserId();
    }

    public final boolean isVideo() {
        int i = this.postsMsgType;
        if (i != 3) {
            if (i != 4) {
                return false;
            }
        }
        return true;
    }
}
