package com.one.cucumber.video;

import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.shuyu.gsyvideoplayer.C11665e;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

/* renamed from: com.one.cucumber.video.i */
/* loaded from: classes4.dex */
public class C10833i {

    /* renamed from: a */
    private static final boolean f36912a = false;

    /* renamed from: b */
    private static final String f36913b = "TCTT";

    /* renamed from: c */
    private static volatile C10833i f36914c;

    /* renamed from: com.one.cucumber.video.i$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10834a {

        /* renamed from: a */
        public static final int f36915a = 5;

        /* renamed from: b */
        public static final int f36916b = 60;

        /* renamed from: c */
        public static final boolean f36917c = false;

        /* renamed from: d */
        public static final int f36918d = 3000;
    }

    /* renamed from: a */
    public static void m35640a(String str) {
    }

    /* renamed from: a */
    public static void m35638a(Throwable th, String str) {
    }

    private C10833i() {
    }

    /* renamed from: a */
    public static C10833i m35643a() {
        if (f36914c == null) {
            synchronized (C10833i.class) {
                if (f36914c == null) {
                    f36914c = new C10833i();
                }
            }
        }
        return f36914c;
    }

    /* renamed from: a */
    public void m35641a(VideoPlayer videoPlayer, VideoDetail videoDetail, UserInfoBean userInfoBean) throws PlayPermissionNotInitException {
        if (videoPlayer == null || videoDetail == null || userInfoBean == null) {
            throw new PlayPermissionNotInitException(" missing required parameters");
        }
        if (videoDetail.getMovPackageId() != 1 || videoDetail.isHasBuy()) {
            videoPlayer.setPayShowMovFlag(false);
        } else {
            videoPlayer.setPayMovPrice();
            videoPlayer.setPayShowMovFlag(true);
        }
        if (!(videoDetail.getRemainPlayCnt() > 0 && videoDetail.getIsLimit() == 0 && videoDetail.getIsHot() == 0) && (!(userInfoBean.getIsExpired() == 1 && videoDetail.getIsLimit() == 0 && videoDetail.getIsHot() == 0) && !videoDetail.isHasBuy())) {
            videoPlayer.setVideoVipFlagState(1);
        } else {
            videoPlayer.setVideoVipFlagState(0);
        }
        if (userInfoBean != null && videoDetail.getUploaderInviteCode().equals(userInfoBean.getMyInviteCode())) {
            videoPlayer.setVideoVipFlagState(0);
            videoPlayer.setPayShowMovFlag(false);
        }
        videoPlayer.setIsFree(videoDetail.getIsFree());
        videoPlayer.setEndTime(videoDetail.getEndTime());
        videoPlayer.setIsHot(videoDetail.getIsHot());
        videoPlayer.setIsLimit(videoDetail.getIsLimit());
        if (videoDetail.getIsFree() == 1 && userInfoBean.getIsExpired() != 1 && C8942a.m41301a()) {
            videoPlayer.setVideoVipFlagState(0);
        }
        int id = videoDetail.getId();
        if (videoDetail.getIsLimit() == 1) {
            if (C8944c.m41282b(id) != null) {
                videoPlayer.setVideoVipFlagState(0);
                videoPlayer.setPayShowMovFlag(false);
                videoPlayer.setHotVideoFlag(false);
                return;
            }
            videoPlayer.setHotVideoFlag(true);
        } else if (videoDetail.getIsHot() != 1) {
        } else {
            if (C8943b.m41290b(id) != null) {
                videoPlayer.setVideoVipFlagState(0);
                videoPlayer.setPayShowMovFlag(false);
                videoPlayer.setHotVideoFlag(false);
                return;
            }
            videoPlayer.setHotVideoFlag(true);
        }
    }

    /* renamed from: a */
    public void m35642a(ShortVideoPlayer shortVideoPlayer, VideoRemainPlayCntBean videoRemainPlayCntBean, UserInfoBean userInfoBean) throws PlayPermissionNotInitException {
        if (shortVideoPlayer == null || videoRemainPlayCntBean == null || userInfoBean == null) {
            throw new PlayPermissionNotInitException(" missing required parameters");
        }
        if (videoRemainPlayCntBean.getMovPackageId() != 1 || videoRemainPlayCntBean.isHasBuy()) {
            shortVideoPlayer.setPayShowMovFlag(false);
        } else {
            shortVideoPlayer.setPayShowMovFlag(true);
        }
        if (userInfoBean == null || (!(videoRemainPlayCntBean.getRemainPlayCnt() > 0 && videoRemainPlayCntBean.getIsLimit() == 0 && videoRemainPlayCntBean.getIsHot() == 0) && (!(userInfoBean.getIsExpired() == 1 && videoRemainPlayCntBean.getIsLimit() == 0 && videoRemainPlayCntBean.getIsHot() == 0) && !videoRemainPlayCntBean.isHasBuy()))) {
            shortVideoPlayer.setVideoVipFlagState(1);
        } else {
            shortVideoPlayer.setVideoVipFlagState(0);
        }
        if (userInfoBean != null && videoRemainPlayCntBean.getUploaderInviteCode().equals(userInfoBean.getMyInviteCode())) {
            shortVideoPlayer.setVideoVipFlagState(0);
            shortVideoPlayer.setPayShowMovFlag(false);
        }
        shortVideoPlayer.setIsFree(videoRemainPlayCntBean.getIsFree());
        shortVideoPlayer.setEndTime(videoRemainPlayCntBean.getEndTime());
        if (videoRemainPlayCntBean.getIsFree() == 1 && userInfoBean != null && userInfoBean.getIsExpired() != 1 && C8942a.m41301a()) {
            shortVideoPlayer.setVideoVipFlagState(0);
        }
        int movId = videoRemainPlayCntBean.getMovId();
        if (videoRemainPlayCntBean.getIsLimit() == 1) {
            if (C8944c.m41282b(movId) != null) {
                shortVideoPlayer.setHotVideoFlag(false);
                shortVideoPlayer.setVideoVipFlagState(0);
                shortVideoPlayer.setPayShowMovFlag(false);
                return;
            }
            shortVideoPlayer.setHotVideoFlag(true);
        } else if (videoRemainPlayCntBean.getIsHot() != 1) {
        } else {
            if (C8943b.m41290b(movId) != null) {
                shortVideoPlayer.setHotVideoFlag(false);
                shortVideoPlayer.setVideoVipFlagState(0);
                shortVideoPlayer.setPayShowMovFlag(false);
                return;
            }
            shortVideoPlayer.setHotVideoFlag(true);
        }
    }

    /* renamed from: a */
    public boolean m35639a(String str, int i) {
        try {
            new ServerSocket(i, 10, InetAddress.getByName(str)).close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m35636b(String str) {
        return str != null && str.contains(".m3u8");
    }

    /* renamed from: c */
    public static boolean m35635c(String str) {
        return str != null && str.contains(".mp4");
    }

    /* renamed from: b */
    public static boolean m35637b() {
        return C11665e.m33031a().isPlaying();
    }
}
