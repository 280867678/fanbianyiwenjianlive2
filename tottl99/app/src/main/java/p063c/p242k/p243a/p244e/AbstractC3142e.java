package p063c.p242k.p243a.p244e;

import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHome;
import com.limit.shortvideo.p348dc.ActionStatus;
import com.limit.shortvideo.p348dc.AttentionData;
import com.limit.shortvideo.p348dc.HotShortVideoData;
import com.limit.shortvideo.p348dc.LikeVideo;
import com.limit.shortvideo.p348dc.LongAdData;
import com.limit.shortvideo.p348dc.MarqueeData;
import com.limit.shortvideo.p348dc.ShortVideoComment;
import com.limit.shortvideo.p348dc.ShortVideoIsPlay;
import com.limit.shortvideo.p348dc.ShortVideoShare;
import com.limit.shortvideo.p348dc.TagData;
import com.limit.shortvideo.p348dc.UpLoadLimit;
import com.limit.shortvideo.p348dc.VideoInfo;
import com.limit.shortvideo.p348dc.VideoShortAd;
import java.util.List;
import p393d.p394a.AbstractC6883g;
import p472k.p475b0.AbstractC7629c;
import p472k.p475b0.AbstractC7631e;
import p472k.p475b0.AbstractC7641o;

/* renamed from: c.k.a.e.e */
/* loaded from: classes.dex */
public interface AbstractC3142e {
    @AbstractC7631e
    @AbstractC7641o("/api/shareVideo")
    /* renamed from: a */
    AbstractC6883g<BaseEntity<ShortVideoShare>> mo10580a(@AbstractC7629c("video_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/isVideoData")
    /* renamed from: b */
    AbstractC6883g<BaseEntity<ShortVideoIsPlay>> mo10581b(@AbstractC7629c("video_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/likeList")
    /* renamed from: c */
    AbstractC6883g<BaseEntity<List<ShortVideoBean>>> mo10582c(@AbstractC7629c("page") int i, @AbstractC7629c("size") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/userLike")
    /* renamed from: d */
    AbstractC6883g<BaseEntity<LikeVideo>> mo10583d(@AbstractC7629c("video_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/userVideo")
    /* renamed from: e */
    AbstractC6883g<BaseEntity<VideoInfo>> mo10584e(@AbstractC7629c("page") int i, @AbstractC7629c("size") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/marqueetotal")
    /* renamed from: f */
    AbstractC6883g<BaseEntity<Object>> mo10585f(@AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/userCommentList")
    /* renamed from: g */
    AbstractC6883g<BaseEntity<ShortVideoComment>> mo10586g(@AbstractC7629c("video_id") String str, @AbstractC7629c("page") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/videorb")
    /* renamed from: h */
    AbstractC6883g<BaseEntity<HotShortVideoData>> mo10587h(@AbstractC7629c("page") int i, @AbstractC7629c("size") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/userComment")
    /* renamed from: i */
    AbstractC6883g<BaseEntity<Object>> mo10588i(@AbstractC7629c("video_id") String str, @AbstractC7629c("video_name") String str2, @AbstractC7629c("content") String str3);

    @AbstractC7641o("/api/marquee")
    /* renamed from: j */
    AbstractC6883g<BaseEntity<MarqueeData>> mo10589j();

    @AbstractC7641o("/api/usertag")
    /* renamed from: k */
    AbstractC6883g<BaseEntity<TagData>> mo10590k();

    @AbstractC7631e
    @AbstractC7641o("/api/shortvideototal")
    /* renamed from: l */
    AbstractC6883g<BaseEntity<Object>> mo10591l(@AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/attention")
    /* renamed from: m */
    AbstractC6883g<BaseEntity<ActionStatus>> mo10592m(@AbstractC7629c("p_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/getOtherData")
    /* renamed from: n */
    AbstractC6883g<BaseEntity<ShortVideoHome>> mo10593n(@AbstractC7629c("p_id") String str, @AbstractC7629c("page") int i, @AbstractC7629c("size") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/usertagadd")
    /* renamed from: o */
    AbstractC6883g<BaseEntity<Object>> mo10594o(@AbstractC7629c("user_tags") String str);

    @AbstractC7641o("/api/attentionList")
    /* renamed from: p */
    AbstractC6883g<BaseEntity<List<AttentionData>>> mo10595p();

    @AbstractC7641o("/api/longVideoAdvertisement")
    /* renamed from: q */
    AbstractC6883g<BaseEntity<LongAdData>> mo10596q();

    @AbstractC7631e
    @AbstractC7641o("/api/usertime")
    /* renamed from: r */
    AbstractC6883g<BaseEntity<Object>> mo10597r(@AbstractC7629c("start_time") long j, @AbstractC7629c("end_time") long j2);

    @AbstractC7641o("/api/getUpdateConfing")
    /* renamed from: s */
    AbstractC6883g<BaseEntity<UpLoadLimit>> mo10598s();

    @AbstractC7641o("/api/videogg")
    /* renamed from: t */
    AbstractC6883g<BaseEntity<VideoShortAd>> mo10599t();
}
