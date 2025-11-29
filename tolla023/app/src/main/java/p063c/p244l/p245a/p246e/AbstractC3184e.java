package p063c.p244l.p245a.p246e;

import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHome;
import com.limit.shortvideo.p352dc.ActionStatus;
import com.limit.shortvideo.p352dc.AttentionData;
import com.limit.shortvideo.p352dc.HotShortVideoData;
import com.limit.shortvideo.p352dc.LikeVideo;
import com.limit.shortvideo.p352dc.LongAdData;
import com.limit.shortvideo.p352dc.MarqueeData;
import com.limit.shortvideo.p352dc.MyShortVideoBean;
import com.limit.shortvideo.p352dc.ShortVideoComment;
import com.limit.shortvideo.p352dc.ShortVideoIsPlay;
import com.limit.shortvideo.p352dc.ShortVideoShare;
import com.limit.shortvideo.p352dc.TagData;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.limit.shortvideo.p352dc.UpLoadVideoResult;
import com.limit.shortvideo.p352dc.UpdateCover;
import com.limit.shortvideo.p352dc.UploadData;
import com.limit.shortvideo.p352dc.VideoInfo;
import com.limit.shortvideo.p352dc.VideoShortAd;
import java.util.HashMap;
import java.util.List;
import p397d.p398a.AbstractC7252g;
import p451h.AbstractC7656d0;
import p451h.C7926z;
import p475k.p478b0.AbstractC8022c;
import p475k.p478b0.AbstractC8024e;
import p475k.p478b0.AbstractC8029j;
import p475k.p478b0.AbstractC8031l;
import p475k.p478b0.AbstractC8034o;
import p475k.p478b0.AbstractC8036q;

/* renamed from: c.l.a.e.e */
/* loaded from: classes.dex */
public interface AbstractC3184e {
    @AbstractC8034o("/api/getUpdateConfing")
    /* renamed from: A */
    AbstractC7252g<BaseEntity<UpLoadLimit>> m15940A();

    @AbstractC8034o("/api/videogg")
    /* renamed from: B */
    AbstractC7252g<BaseEntity<VideoShortAd>> m15939B();

    @AbstractC8024e
    @AbstractC8034o("/api/shareVideo")
    /* renamed from: a */
    AbstractC7252g<BaseEntity<ShortVideoShare>> m15938a(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/isVideoData")
    /* renamed from: b */
    AbstractC7252g<BaseEntity<ShortVideoIsPlay>> m15937b(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/delUserVideo")
    /* renamed from: c */
    AbstractC7252g<BaseEntity<Object>> m15936c(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/likeList")
    /* renamed from: d */
    AbstractC7252g<BaseEntity<List<ShortVideoBean>>> m15935d(@AbstractC8022c("page") int i, @AbstractC8022c("size") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/coverPicture")
    /* renamed from: e */
    AbstractC7252g<BaseEntity<UpdateCover>> m15934e(@AbstractC8022c("urlpath") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/userLike")
    /* renamed from: f */
    AbstractC7252g<BaseEntity<LikeVideo>> m15933f(@AbstractC8022c("video_id") String str);

    @AbstractC8034o("/file")
    @AbstractC8031l
    /* renamed from: g */
    AbstractC7252g<BaseEntity<UpLoadVideoResult>> m15932g(@AbstractC8029j HashMap<String, String> hashMap, @AbstractC8036q("type") AbstractC7656d0 abstractC7656d0, @AbstractC8036q C7926z.C7929c c7929c);

    @AbstractC8024e
    @AbstractC8034o("/api/userVideo")
    /* renamed from: h */
    AbstractC7252g<BaseEntity<VideoInfo>> m15931h(@AbstractC8022c("page") int i, @AbstractC8022c("size") int i2);

    @AbstractC8034o("/api/urlVideo")
    /* renamed from: i */
    AbstractC7252g<BaseEntity<UploadData>> m15930i();

    @AbstractC8024e
    @AbstractC8034o("/api/marqueetotal")
    /* renamed from: j */
    AbstractC7252g<BaseEntity<Object>> m15929j(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/userCommentList")
    /* renamed from: k */
    AbstractC7252g<BaseEntity<ShortVideoComment>> m15928k(@AbstractC8022c("video_id") String str, @AbstractC8022c("page") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/videorb")
    /* renamed from: l */
    AbstractC7252g<BaseEntity<HotShortVideoData>> m15927l(@AbstractC8022c("page") int i, @AbstractC8022c("size") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/userComment")
    /* renamed from: m */
    AbstractC7252g<BaseEntity<Object>> m15926m(@AbstractC8022c("video_id") String str, @AbstractC8022c("video_name") String str2, @AbstractC8022c("content") String str3);

    @AbstractC8034o("/api/marquee")
    /* renamed from: n */
    AbstractC7252g<BaseEntity<MarqueeData>> m15925n();

    @AbstractC8034o("/api/usertag")
    /* renamed from: o */
    AbstractC7252g<BaseEntity<TagData>> m15924o();

    @AbstractC8024e
    @AbstractC8034o("/api/saveVideo")
    /* renamed from: p */
    AbstractC7252g<BaseEntity<Object>> m15923p(@AbstractC8022c("video_id") String str, @AbstractC8022c("name") String str2, @AbstractC8022c("urlpath") String str3, @AbstractC8022c("video_time") int i);

    @AbstractC8034o("/api/getData")
    /* renamed from: q */
    AbstractC7252g<BaseEntity<MyShortVideoBean>> m15922q();

    @AbstractC8024e
    @AbstractC8034o("/api/shortvideototal")
    /* renamed from: r */
    AbstractC7252g<BaseEntity<Object>> m15921r(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/attention")
    /* renamed from: s */
    AbstractC7252g<BaseEntity<ActionStatus>> m15920s(@AbstractC8022c("p_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/isTop")
    /* renamed from: t */
    AbstractC7252g<BaseEntity<ActionStatus>> m15919t(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/getOtherData")
    /* renamed from: u */
    AbstractC7252g<BaseEntity<ShortVideoHome>> m15918u(@AbstractC8022c("p_id") String str, @AbstractC8022c("page") int i, @AbstractC8022c("size") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/usertagadd")
    /* renamed from: v */
    AbstractC7252g<BaseEntity<Object>> m15917v(@AbstractC8022c("user_tags") String str);

    @AbstractC8034o("/api/attentionList")
    /* renamed from: w */
    AbstractC7252g<BaseEntity<List<AttentionData>>> m15916w();

    @AbstractC8034o("/api/longVideoAdvertisement")
    /* renamed from: x */
    AbstractC7252g<BaseEntity<LongAdData>> m15915x();

    @AbstractC8024e
    @AbstractC8034o("/api/usertime")
    /* renamed from: y */
    AbstractC7252g<BaseEntity<Object>> m15914y(@AbstractC8022c("start_time") long j, @AbstractC8022c("end_time") long j2);

    @AbstractC8024e
    @AbstractC8034o("/api/addVideo")
    /* renamed from: z */
    AbstractC7252g<BaseEntity<Object>> m15913z(@AbstractC8022c("name") String str, @AbstractC8022c("urlpath") String str2, @AbstractC8022c("video_time") int i, @AbstractC8022c("address") String str3);
}
