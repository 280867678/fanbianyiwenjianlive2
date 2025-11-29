package p063c.p242k.p243a.p244e;

import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHome;
import com.limit.shortvideo.p347dc.ActionStatus;
import com.limit.shortvideo.p347dc.AttentionData;
import com.limit.shortvideo.p347dc.HotShortVideoData;
import com.limit.shortvideo.p347dc.LikeVideo;
import com.limit.shortvideo.p347dc.LongAdData;
import com.limit.shortvideo.p347dc.MarqueeData;
import com.limit.shortvideo.p347dc.ShortVideoComment;
import com.limit.shortvideo.p347dc.ShortVideoIsPlay;
import com.limit.shortvideo.p347dc.ShortVideoShare;
import com.limit.shortvideo.p347dc.TagData;
import com.limit.shortvideo.p347dc.UpLoadLimit;
import com.limit.shortvideo.p347dc.VideoInfo;
import com.limit.shortvideo.p347dc.VideoShortAd;
import java.util.List;
import p392d.p393a.AbstractC6910g;
import p469k.p472b0.AbstractC7656c;
import p469k.p472b0.AbstractC7658e;
import p469k.p472b0.AbstractC7668o;

/* renamed from: c.k.a.e.e */
/* loaded from: classes.dex */
public interface AbstractC3160e {
    @AbstractC7658e
    @AbstractC7668o("/api/shareVideo")
    /* renamed from: a */
    AbstractC6910g<BaseEntity<ShortVideoShare>> m14942a(@AbstractC7656c("video_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/isVideoData")
    /* renamed from: b */
    AbstractC6910g<BaseEntity<ShortVideoIsPlay>> m14941b(@AbstractC7656c("video_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/likeList")
    /* renamed from: c */
    AbstractC6910g<BaseEntity<List<ShortVideoBean>>> m14940c(@AbstractC7656c("page") int i, @AbstractC7656c("size") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/userLike")
    /* renamed from: d */
    AbstractC6910g<BaseEntity<LikeVideo>> m14939d(@AbstractC7656c("video_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/userVideo")
    /* renamed from: e */
    AbstractC6910g<BaseEntity<VideoInfo>> m14938e(@AbstractC7656c("page") int i, @AbstractC7656c("size") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/marqueetotal")
    /* renamed from: f */
    AbstractC6910g<BaseEntity<Object>> m14937f(@AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/userCommentList")
    /* renamed from: g */
    AbstractC6910g<BaseEntity<ShortVideoComment>> m14936g(@AbstractC7656c("video_id") String str, @AbstractC7656c("page") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/videorb")
    /* renamed from: h */
    AbstractC6910g<BaseEntity<HotShortVideoData>> m14935h(@AbstractC7656c("page") int i, @AbstractC7656c("size") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/userComment")
    /* renamed from: i */
    AbstractC6910g<BaseEntity<Object>> m14934i(@AbstractC7656c("video_id") String str, @AbstractC7656c("video_name") String str2, @AbstractC7656c("content") String str3);

    @AbstractC7668o("/api/marquee")
    /* renamed from: j */
    AbstractC6910g<BaseEntity<MarqueeData>> m14933j();

    @AbstractC7668o("/api/usertag")
    /* renamed from: k */
    AbstractC6910g<BaseEntity<TagData>> m14932k();

    @AbstractC7658e
    @AbstractC7668o("/api/shortvideototal")
    /* renamed from: l */
    AbstractC6910g<BaseEntity<Object>> m14931l(@AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/attention")
    /* renamed from: m */
    AbstractC6910g<BaseEntity<ActionStatus>> m14930m(@AbstractC7656c("p_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/getOtherData")
    /* renamed from: n */
    AbstractC6910g<BaseEntity<ShortVideoHome>> m14929n(@AbstractC7656c("p_id") String str, @AbstractC7656c("page") int i, @AbstractC7656c("size") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/usertagadd")
    /* renamed from: o */
    AbstractC6910g<BaseEntity<Object>> m14928o(@AbstractC7656c("user_tags") String str);

    @AbstractC7668o("/api/attentionList")
    /* renamed from: p */
    AbstractC6910g<BaseEntity<List<AttentionData>>> m14927p();

    @AbstractC7668o("/api/longVideoAdvertisement")
    /* renamed from: q */
    AbstractC6910g<BaseEntity<LongAdData>> m14926q();

    @AbstractC7658e
    @AbstractC7668o("/api/usertime")
    /* renamed from: r */
    AbstractC6910g<BaseEntity<Object>> m14925r(@AbstractC7656c("start_time") long j, @AbstractC7656c("end_time") long j2);

    @AbstractC7668o("/api/getUpdateConfing")
    /* renamed from: s */
    AbstractC6910g<BaseEntity<UpLoadLimit>> m14924s();

    @AbstractC7668o("/api/videogg")
    /* renamed from: t */
    AbstractC6910g<BaseEntity<VideoShortAd>> m14923t();
}
