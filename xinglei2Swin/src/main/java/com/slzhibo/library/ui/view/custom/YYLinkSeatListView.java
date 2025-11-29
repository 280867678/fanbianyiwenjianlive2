package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkSeatAdapter;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;
import com.slzhibo.library.ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class YYLinkSeatListView extends RelativeLayout {
    private YYLinkApplyEntity anchorEntity;
    private MicVoiceView anchorMicView;
    private int currentLinkMode;
    private boolean isAnchorMode;
    private ImageView ivAnchorAvatar;
    private ImageView ivAnchorAvatar_2;
    private ImageView ivAnchorMute;
    private ImageView ivAnchorMuteBg;
    private ImageView ivLock;
    private ImageView ivMute;
    private ImageView ivMuteBg;
    private ImageView ivSingleMute;
    private ImageView ivSingleMuteBg;
    private ImageView ivUserAvatar_2;
    private YYLinkCallback linkCallback;
    private LinearLayout llLinkSeatBg_1;
    private LinearLayout llLinkSeatBg_2;
    private Context mContext;
    private RecyclerView recyclerView;
    private YYLinkSeatAdapter seatAdapter;
    private MicVoiceView singleMicView;
    private TextView tvAnchorLike;
    private TextView tvAnchorLike_2;
    private TextView tvAnchorName;
    private TextView tvAnchorName_2;
    private TextView tvUserLike_2;
    private TextView tvUserName_2;
    private MicVoiceView userMicView;

    public YYLinkSeatListView(Context context) {
        this(context, null);
    }

    public YYLinkSeatListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isAnchorMode = null;
        initView(context);
    }

    private void initView(Context context) {
        this.mContext = context;
        RelativeLayout.inflate(this.mContext, R.layout.fq_layout_yy_link_seat_view, this);
        this.llLinkSeatBg_1 = (LinearLayout) findViewById(R.id.ll_link_seat_bg_1);
        this.ivAnchorAvatar = (ImageView) findViewById(R.id.iv_anchor_avatar);
        this.tvAnchorName = (TextView) findViewById(R.id.tv_anchor_name);
        this.llLinkSeatBg_2 = (LinearLayout) findViewById(R.id.ll_link_seat_bg_2);
        this.ivAnchorAvatar_2 = (ImageView) findViewById(R.id.iv_anchor_avatar_2);
        this.tvAnchorName_2 = (TextView) findViewById(R.id.tv_anchor_name_2);
        this.tvAnchorLike_2 = (TextView) findViewById(R.id.tv_anchor_like_2);
        this.ivUserAvatar_2 = (ImageView) findViewById(R.id.iv_user_avatar);
        this.tvUserName_2 = (TextView) findViewById(R.id.tv_user_name);
        this.tvUserLike_2 = (TextView) findViewById(R.id.tv_user_like);
        this.recyclerView = (RecyclerView) findViewById(R.id.rv_seat);
        this.ivMute = (ImageView) findViewById(R.id.iv_mute);
        this.ivLock = (ImageView) findViewById(R.id.iv_lock);
        this.anchorMicView = (MicVoiceView) findViewById(R.id.anchor_mic_view);
        this.userMicView = (MicVoiceView) findViewById(R.id.user_mic_view);
        this.ivAnchorMute = (ImageView) findViewById(R.id.iv_anchor_mute);
        this.ivAnchorMuteBg = (ImageView) findViewById(R.id.iv_anchor_mute_bg);
        this.ivMuteBg = (ImageView) findViewById(R.id.iv_mute_bg);
        this.singleMicView = (MicVoiceView) findViewById(R.id.single_mic_view);
        this.ivSingleMuteBg = (ImageView) findViewById(R.id.iv_single_mute_bg);
        this.ivSingleMute = (ImageView) findViewById(R.id.iv_single_mute);
        this.tvAnchorLike = (TextView) findViewById(R.id.tv_anchor_like);
        initSeatAdapter();
        this.ivAnchorAvatar.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (YYLinkSeatListView.this.linkCallback != null && YYLinkSeatListView.this.getSeatAdapterData().size() >= 1) {
                    view = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                    if (!TextUtils.isEmpty(view.userId) || YYLinkSeatListView.this.isAnchorMode) {
                        YYLinkSeatListView.this.linkCallback.onClickLinkRTCUserListener(YYLinkSeatListView.this.isAnchorMode ? 2 : 3, view);
                    }
                }
            }
        });
        this.ivAnchorAvatar_2.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (YYLinkSeatListView.this.linkCallback != null) {
                    int i = 2;
                    if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                        view = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                        if (!TextUtils.isEmpty(view.userId) || YYLinkSeatListView.this.isAnchorMode) {
                            YYLinkCallback access$000 = YYLinkSeatListView.this.linkCallback;
                            if (!YYLinkSeatListView.this.isAnchorMode) {
                                i = 3;
                            }
                            access$000.onClickLinkRTCUserListener(i, view);
                        }
                    }
                }
            }
        });
        this.ivUserAvatar_2.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                    view = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                    if (TextUtils.isEmpty(view.userId) && !YYLinkSeatListView.this.isAnchorMode) {
                        return;
                    }
                    if (TextUtils.isEmpty(view.userId)) {
                        if (YYLinkSeatListView.this.linkCallback != null) {
                            YYLinkSeatListView.this.linkCallback.onClickLinkRTCUserListener(4, view);
                        }
                    } else if (YYLinkSeatListView.this.linkCallback != null) {
                        YYLinkSeatListView.this.linkCallback.onClickLinkRTCUserListener(YYLinkSeatListView.this.isAnchorMode ? 1 : 3, view);
                    }
                }
            }
        });
    }

    public void initAnchorSeatData(String str, String str2, String str3, long j, int i) {
        this.isAnchorMode = true;
        this.currentLinkMode = i;
        this.anchorEntity = new YYLinkApplyEntity();
        YYLinkApplyEntity yYLinkApplyEntity = this.anchorEntity;
        yYLinkApplyEntity.rtcUid = j;
        yYLinkApplyEntity.userId = str;
        yYLinkApplyEntity.userName = str2;
        yYLinkApplyEntity.userAvatar = str3;
        yYLinkApplyEntity.seat = String.valueOf(1);
        this.anchorEntity.likeCount = String.valueOf(0);
        str = this.anchorEntity;
        str.isSpeak = false;
        str.setLockSeatStatus(false);
        this.anchorEntity.setMuteStatus(false);
        initDefaultSeatDataList(i, getDefaultSeatList(i));
    }

    public void initAudienceSeatData(List<YYLinkApplyEntity> list) {
        int i = 0;
        this.isAnchorMode = false;
        if (list == null || list.isEmpty()) {
            while (i < 8) {
                YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
                yYLinkApplyEntity.userId = null;
                i++;
                yYLinkApplyEntity.seat = String.valueOf(i);
                yYLinkApplyEntity.userName = this.mContext.getString(R.string.fq_text_list_empty_waiting);
                String str = "0";
                yYLinkApplyEntity.isQuiet = str;
                yYLinkApplyEntity.likeCount = str;
                yYLinkApplyEntity.seatStatus = "1";
                list.add(yYLinkApplyEntity);
            }
        }
        initDefaultSeatDataList(list.size(), list);
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$ddKJEzmvSSUmMjYM0Bq1-KotDYA(list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
            }
        });
    }

    static /* synthetic */ Boolean lambda$initAudienceSeatData$0(List list, List list2) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list2) {
            for (YYLinkApplyEntity yYLinkApplyEntity2 : list) {
                if (TextUtils.equals(yYLinkApplyEntity2.seat, yYLinkApplyEntity.seat)) {
                    yYLinkApplyEntity.rtcUid = yYLinkApplyEntity2.rtcUid;
                    yYLinkApplyEntity.userId = yYLinkApplyEntity2.userId;
                    yYLinkApplyEntity.userName = yYLinkApplyEntity2.userName;
                    yYLinkApplyEntity.sex = yYLinkApplyEntity2.sex;
                    yYLinkApplyEntity.userAvatar = yYLinkApplyEntity2.userAvatar;
                    yYLinkApplyEntity.seat = yYLinkApplyEntity2.seat;
                    yYLinkApplyEntity.likeCount = yYLinkApplyEntity2.likeCount;
                    yYLinkApplyEntity.isQuiet = yYLinkApplyEntity2.isQuiet;
                    yYLinkApplyEntity.seatStatus = yYLinkApplyEntity2.seatStatus;
                    yYLinkApplyEntity.expGrade = yYLinkApplyEntity2.expGrade;
                    yYLinkApplyEntity.guardType = yYLinkApplyEntity2.guardType;
                    yYLinkApplyEntity.userOpenId = yYLinkApplyEntity2.userOpenId;
                    yYLinkApplyEntity.userAppId = yYLinkApplyEntity2.userAppId;
                    yYLinkApplyEntity.role = yYLinkApplyEntity2.role;
                }
            }
        }
        return Boolean.valueOf(true);
    }

    public void changeSeatNumMode(int i) {
        List seatAdapterData = getSeatAdapterData();
        if (i == 1) {
            this.llLinkSeatBg_1.setVisibility(0);
            this.llLinkSeatBg_2.setVisibility(4);
            this.recyclerView.setVisibility(4);
            updateAnchorInfoBySingleMode(getAnchorEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 1) {
                setSeatAdapterData(formatSeatDataList(1));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 1));
            }
            changeAnimStatus(this.userMicView, false);
            changeAnimStatus(this.anchorMicView, false);
        } else if (i == 2) {
            this.llLinkSeatBg_1.setVisibility(4);
            this.llLinkSeatBg_2.setVisibility(0);
            this.recyclerView.setVisibility(4);
            updateAnchorInfoByDoubleMode(getAnchorEntityByDoubleLinkMode());
            updateUserInfoByDoubleMode(getUserEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 2) {
                setSeatAdapterData(formatSeatDataList(2));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 2));
            }
            changeAnimStatus(this.singleMicView, false);
        } else if (i == 4 || i == 8) {
            this.llLinkSeatBg_1.setVisibility(4);
            this.llLinkSeatBg_2.setVisibility(4);
            this.recyclerView.setVisibility(0);
            if (seatAdapterData == null || seatAdapterData.size() <= i) {
                setSeatAdapterData(formatSeatDataList(i));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, i));
            }
            changeAnimStatus(this.userMicView, false);
            changeAnimStatus(this.anchorMicView, false);
            changeAnimStatus(this.singleMicView, false);
        }
        this.currentLinkMode = i;
    }

    public void switchUserMuteMode(final String str, final boolean z) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$B_cgRXG4GqrtupVuDHLsASe6VF0(str, z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                int i = 4;
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.ivMute.setVisibility(z ? 4 : 0);
                    YYLinkSeatListView.this.ivMuteBg.setVisibility(z ? 4 : 0);
                    bool = YYLinkSeatListView.this;
                    bool.startPlaySpeakAnim(bool.userMicView, YYLinkSeatListView.this.getUserEntityByDoubleLinkMode());
                }
                if (YYLinkSeatListView.this.isAnchorByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.ivAnchorMute.setVisibility(z ? 4 : 0);
                    YYLinkSeatListView.this.ivAnchorMuteBg.setVisibility(z ? 4 : 0);
                    bool = YYLinkSeatListView.this;
                    bool.startPlaySpeakAnim(bool.anchorMicView, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
                }
                if (YYLinkSeatListView.this.isSingleLinkModeAndUpdate() != null) {
                    YYLinkSeatListView.this.ivSingleMute.setVisibility(z ? 4 : 0);
                    bool = YYLinkSeatListView.this.ivSingleMuteBg;
                    if (!z) {
                        i = 0;
                    }
                    bool.setVisibility(i);
                    bool = YYLinkSeatListView.this;
                    bool.startPlaySpeakAnim(bool.singleMicView, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$switchUserMuteMode$1(String str, boolean z, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.setMuteStatus(true ^ z);
            }
        }
        return Boolean.valueOf(true);
    }

    public void switchUserLockMode(final int i, String str) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$Rlg2GdS316Bqs2OAVbFSYA61ihk(i, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(i) != null) {
                    YYLinkSeatListView.this.ivLock.setVisibility(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().isLockSeatStatus() ? 0 : 4);
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$switchUserLockMode$2(int i, String str, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(String.valueOf(i), yYLinkApplyEntity.seat)) {
                yYLinkApplyEntity.seatStatus = str;
            }
        }
        return Boolean.valueOf(1);
    }

    public void removeUserLink(String str) {
        if (this.currentLinkMode != 1) {
            if (isUserByDoubleLinkMode(str)) {
                updateUserInfoByDoubleMode(null);
            }
            Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$7oMK9jR5LMAjMVcFZR75cS4ZQ_c(this, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
                public void accept(Boolean bool) {
                    YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    public /* synthetic */ Boolean lambda$removeUserLink$3$YYLinkSeatListView(String str, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.userId = null;
                yYLinkApplyEntity.userName = this.mContext.getString(R.string.fq_text_list_empty_waiting);
                String str2 = "0";
                yYLinkApplyEntity.isQuiet = str2;
                yYLinkApplyEntity.likeCount = str2;
                yYLinkApplyEntity.seatStatus = "1";
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateLikeCount(final String str, String str2) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$rU0Ne7R1gdy6jUjsS6DQSKVMc0w(str, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.tvUserLike_2.setVisibility(0);
                    YYLinkSeatListView.this.tvUserLike_2.setText(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().likeCount);
                }
                if (YYLinkSeatListView.this.isAnchorByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.tvAnchorLike_2.setVisibility(0);
                    YYLinkSeatListView.this.tvAnchorLike_2.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
                }
                if (YYLinkSeatListView.this.isSingleLinkModeAndUpdate() != null) {
                    YYLinkSeatListView.this.tvAnchorLike.setVisibility(0);
                    YYLinkSeatListView.this.tvAnchorLike.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateLikeCount$4(String str, String str2, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.likeCount = String.valueOf(NumberUtils.string2int(yYLinkApplyEntity.likeCount) + NumberUtils.string2int(str2));
            }
        }
        return Boolean.valueOf(true);
    }

    public void userJoinLinkSeat(final YYLinkApplyEntity yYLinkApplyEntity) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$T9yi71gYUDoIZUCvP6sGoKLq7_I(yYLinkApplyEntity)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.currentLinkMode == 2) {
                    YYLinkSeatListView.this.updateUserInfoByDoubleMode(yYLinkApplyEntity);
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$userJoinLinkSeat$5(YYLinkApplyEntity yYLinkApplyEntity, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity2 : list) {
            if (TextUtils.equals(yYLinkApplyEntity.seat, yYLinkApplyEntity2.seat)) {
                yYLinkApplyEntity2.rtcUid = yYLinkApplyEntity.rtcUid;
                yYLinkApplyEntity2.userId = yYLinkApplyEntity.userId;
                yYLinkApplyEntity2.userName = yYLinkApplyEntity.userName;
                yYLinkApplyEntity2.sex = yYLinkApplyEntity.sex;
                yYLinkApplyEntity2.userAvatar = yYLinkApplyEntity.userAvatar;
                yYLinkApplyEntity2.likeCount = yYLinkApplyEntity.likeCount;
                yYLinkApplyEntity2.isQuiet = yYLinkApplyEntity.isQuiet;
                yYLinkApplyEntity2.seatStatus = yYLinkApplyEntity.seatStatus;
                yYLinkApplyEntity2.expGrade = yYLinkApplyEntity.expGrade;
                yYLinkApplyEntity2.guardType = yYLinkApplyEntity.guardType;
                yYLinkApplyEntity2.nobilityType = yYLinkApplyEntity.nobilityType;
                yYLinkApplyEntity2.userOpenId = yYLinkApplyEntity.userOpenId;
                yYLinkApplyEntity2.userAppId = yYLinkApplyEntity.userAppId;
                yYLinkApplyEntity2.role = yYLinkApplyEntity.role;
            }
        }
        return Boolean.valueOf(true);
    }

    public void setUserSpeakBySocket(final List<String> list) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$YWO2fAjmWLrWh51vPo8orRW1g-M(list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                if (bool.booleanValue() != null) {
                    YYLinkSeatListView yYLinkSeatListView;
                    YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                    bool = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                    YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                    if (YYLinkSeatListView.this.isSingleLinkModeAndUpdate()) {
                        anchorEntityByDoubleLinkMode.isSpeak = list.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                        yYLinkSeatListView = YYLinkSeatListView.this;
                        yYLinkSeatListView.startPlaySpeakAnim(yYLinkSeatListView.singleMicView, anchorEntityByDoubleLinkMode);
                    }
                    if (YYLinkSeatListView.this.isDoubleLinkModeAndUpdate()) {
                        bool.isSpeak = list.contains(String.valueOf(bool.rtcUid));
                        yYLinkSeatListView = YYLinkSeatListView.this;
                        yYLinkSeatListView.startPlaySpeakAnim(yYLinkSeatListView.userMicView, bool);
                        anchorEntityByDoubleLinkMode.isSpeak = list.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                        bool = YYLinkSeatListView.this;
                        bool.startPlaySpeakAnim(bool.anchorMicView, anchorEntityByDoubleLinkMode);
                    }
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$setUserSpeakBySocket$6(List list, List list2) throws Exception {
        Boolean valueOf = Boolean.valueOf(false);
        if (list != null) {
            if (!list.isEmpty()) {
                if (list2 != null) {
                    if (!list2.isEmpty()) {
                        for (YYLinkApplyEntity yYLinkApplyEntity : list2) {
                            yYLinkApplyEntity.isSpeak = false;
                        }
                        if (list != null) {
                            for (String str : list) {
                                for (YYLinkApplyEntity yYLinkApplyEntity2 : list2) {
                                    if (!(yYLinkApplyEntity2.rtcUid != NumberUtils.string2long(str) || yYLinkApplyEntity2.isMuteStatus() || TextUtils.isEmpty(yYLinkApplyEntity2.userId))) {
                                        yYLinkApplyEntity2.isSpeak = true;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(true);
                    }
                }
            }
        }
        return valueOf;
    }

    public void clearSeatInfo() {
        int i = this.currentLinkMode;
        if (i == 1) {
            updateAnchorInfoBySingleMode(null);
        } else if (i == 2) {
            updateUserInfoByDoubleMode(null);
            updateAnchorInfoByDoubleMode(null);
        } else {
            Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$yQKmuDyrG6wdRe8wk9Ly0NDKygw()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
                public void accept(Boolean bool) {
                    YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    public /* synthetic */ Boolean lambda$clearSeatInfo$7$YYLinkSeatListView(List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.mContext.getString(R.string.fq_text_list_empty_waiting);
            String str = "0";
            yYLinkApplyEntity.isQuiet = str;
            yYLinkApplyEntity.likeCount = str;
            yYLinkApplyEntity.seatStatus = "1";
        }
        return Boolean.valueOf(true);
    }

    public int getCurrentLinkMode() {
        return this.currentLinkMode;
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    public void onReleaseDataView() {
        setSeatAdapterData(null);
        this.userMicView.setVisibility(4);
        this.userMicView.stop();
        this.anchorMicView.setVisibility(4);
        this.anchorMicView.stop();
        this.singleMicView.setVisibility(4);
        this.singleMicView.stop();
    }

    private void initSeatAdapter() {
        ((DefaultItemAnimator) this.recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.seatAdapter = new YYLinkSeatAdapter(R.layout.fq_item_list_yy_link_seat);
        this.seatAdapter.setHasStableIds(true);
        LayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        this.recyclerView.setAdapter(this.seatAdapter);
        this.recyclerView.setLayoutManager(gridLayoutManager);
        this.seatAdapter.bindToRecyclerView(this.recyclerView);
        this.seatAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.rl_item_view) {
                    YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) baseQuickAdapter.getItem(i);
                    if (yYLinkApplyEntity != null) {
                        if (TextUtils.isEmpty(yYLinkApplyEntity.userId) != null && YYLinkSeatListView.this.isAnchorMode == null) {
                            return;
                        }
                        if (TextUtils.isEmpty(yYLinkApplyEntity.userId) == null) {
                            view = 3;
                            if (i == 0) {
                                if (YYLinkSeatListView.this.linkCallback != 0) {
                                    i = YYLinkSeatListView.this.linkCallback;
                                    if (YYLinkSeatListView.this.isAnchorMode) {
                                        view = 2;
                                    }
                                    i.onClickLinkRTCUserListener(view, yYLinkApplyEntity);
                                }
                            } else if (YYLinkSeatListView.this.linkCallback != 0) {
                                i = YYLinkSeatListView.this.linkCallback;
                                if (YYLinkSeatListView.this.isAnchorMode) {
                                    view = true;
                                }
                                i.onClickLinkRTCUserListener(view, yYLinkApplyEntity);
                            }
                        } else if (YYLinkSeatListView.this.linkCallback != null) {
                            YYLinkSeatListView.this.linkCallback.onClickLinkRTCUserListener(4, yYLinkApplyEntity);
                        }
                    }
                }
            }
        });
    }

    private void initDefaultSeatDataList(int i, List<YYLinkApplyEntity> list) {
        this.currentLinkMode = i;
        setSeatAdapterData(list);
        if (i == 1) {
            this.llLinkSeatBg_1.setVisibility(0);
            this.llLinkSeatBg_2.setVisibility(4);
            this.recyclerView.setVisibility(4);
            updateAnchorInfoBySingleMode(getAnchorEntityByDoubleLinkMode());
        } else if (i == 2) {
            this.llLinkSeatBg_1.setVisibility(4);
            this.llLinkSeatBg_2.setVisibility(0);
            this.recyclerView.setVisibility(4);
            updateAnchorInfoByDoubleMode(getAnchorEntityByDoubleLinkMode());
            updateUserInfoByDoubleMode(getUserEntityByDoubleLinkMode());
        } else if (i == 4 || i == 8) {
            this.llLinkSeatBg_1.setVisibility(4);
            this.llLinkSeatBg_2.setVisibility(4);
            this.recyclerView.setVisibility(0);
        }
    }

    private List<YYLinkApplyEntity> getDefaultSeatList(int i) {
        List<YYLinkApplyEntity> arrayList = new ArrayList();
        arrayList.add(this.anchorEntity);
        i--;
        for (int i2 = 0; i2 < i; i2++) {
            YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.mContext.getString(R.string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.seat = String.valueOf(i2 + 2);
            yYLinkApplyEntity.likeCount = String.valueOf(0);
            yYLinkApplyEntity.setLockSeatStatus(false);
            yYLinkApplyEntity.isSpeak = false;
            yYLinkApplyEntity.setMuteStatus(false);
            arrayList.add(yYLinkApplyEntity);
        }
        return arrayList;
    }

    private List<YYLinkApplyEntity> formatSeatDataList(int i) {
        List<YYLinkApplyEntity> arrayList = new ArrayList(getSeatAdapterData());
        i -= arrayList.size();
        int size = arrayList.size();
        for (int i2 = 0; i2 < i; i2++) {
            YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
            size++;
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.mContext.getString(R.string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.seat = String.valueOf(size);
            yYLinkApplyEntity.likeCount = String.valueOf(0);
            yYLinkApplyEntity.setLockSeatStatus(false);
            yYLinkApplyEntity.isSpeak = false;
            yYLinkApplyEntity.setMuteStatus(false);
            arrayList.add(yYLinkApplyEntity);
        }
        return arrayList;
    }

    private YYLinkApplyEntity getAdapterEntityItem(int i) {
        return (YYLinkApplyEntity) getSeatAdapterData().get(i);
    }

    private void setSeatAdapterData(List<YYLinkApplyEntity> list) {
        this.seatAdapter.setNewData(list);
    }

    private List<YYLinkApplyEntity> getSeatAdapterData() {
        return this.seatAdapter.getData();
    }

    private void updateUserInfoByDoubleMode(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        this.ivLock.setVisibility(4);
        this.ivMute.setVisibility(4);
        this.ivMuteBg.setVisibility(4);
        if (yYLinkApplyEntity == null) {
            this.tvUserName_2.setText(R.string.fq_text_list_empty_waiting);
            this.tvUserLike_2.setVisibility(4);
            GlideUtils.loadTargetToImage(this.mContext, this.ivUserAvatar_2, R.drawable.fq_ic_yy_link_sofa);
            startPlaySpeakAnim(this.userMicView, null);
            return;
        }
        this.tvUserName_2.setText(StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5));
        this.ivLock.setVisibility(yYLinkApplyEntity.isLockSeatStatus() ? 0 : 4);
        if (TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            this.tvUserLike_2.setVisibility(4);
            GlideUtils.loadTargetToImage(this.mContext, this.ivUserAvatar_2, R.drawable.fq_ic_yy_link_sofa);
        } else {
            Context context = this.mContext;
            GlideUtils.loadAvatar(context, this.ivUserAvatar_2, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R.color.fq_colorWhite));
            this.tvUserLike_2.setVisibility(0);
            this.tvUserLike_2.setText(yYLinkApplyEntity.likeCount);
            this.ivMute.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
            ImageView imageView = this.ivMuteBg;
            if (yYLinkApplyEntity.isMuteStatus() != null) {
                i = 0;
            }
            imageView.setVisibility(i);
        }
    }

    private void updateAnchorInfoBySingleMode(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.mContext, this.ivAnchorAvatar, R.drawable.fq_ic_yy_link_sofa);
            this.tvAnchorName.setText(R.string.fq_text_list_empty_waiting);
            this.tvAnchorLike.setVisibility(4);
            this.ivSingleMuteBg.setVisibility(4);
            this.ivSingleMute.setVisibility(4);
            startPlaySpeakAnim(this.singleMicView, null);
            return;
        }
        this.tvAnchorName.setText(StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5));
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.ivAnchorAvatar, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R.color.fq_colorWhite));
        this.tvAnchorLike.setText(yYLinkApplyEntity.likeCount);
        this.tvAnchorLike.setVisibility(0);
        this.ivSingleMuteBg.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.ivSingleMute;
        if (yYLinkApplyEntity.isMuteStatus() != null) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    private void updateAnchorInfoByDoubleMode(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.mContext, this.ivAnchorAvatar_2, R.drawable.fq_ic_yy_link_sofa);
            this.tvAnchorName_2.setText(R.string.fq_text_list_empty_waiting);
            this.tvAnchorLike_2.setVisibility(4);
            this.ivAnchorMute.setVisibility(4);
            this.ivAnchorMuteBg.setVisibility(4);
            startPlaySpeakAnim(this.anchorMicView, null);
            return;
        }
        this.tvAnchorName_2.setText(StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5));
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.ivAnchorAvatar_2, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R.color.fq_colorWhite));
        this.tvAnchorLike_2.setText(yYLinkApplyEntity.likeCount);
        this.ivAnchorMute.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.ivAnchorMuteBg;
        if (yYLinkApplyEntity.isMuteStatus() != null) {
            i = 0;
        }
        imageView.setVisibility(i);
        this.tvAnchorLike_2.setVisibility(0);
    }

    private void startPlaySpeakAnim(MicVoiceView micVoiceView, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity == null) {
            micVoiceView.setVisibility(4);
            micVoiceView.stop();
            return;
        }
        if (yYLinkApplyEntity.isSpeak && !yYLinkApplyEntity.isMuteStatus() && TextUtils.isEmpty(yYLinkApplyEntity.userId) == null) {
            micVoiceView.setVisibility(null);
            micVoiceView.start();
        } else {
            micVoiceView.setVisibility(4);
            micVoiceView.stop();
        }
    }

    private void changeAnimStatus(MicVoiceView micVoiceView, boolean z) {
        if (z) {
            micVoiceView.setVisibility(false);
            micVoiceView.start();
            return;
        }
        micVoiceView.setVisibility(true);
        micVoiceView.stop();
    }

    private boolean isSingleLinkModeAndUpdate() {
        return this.currentLinkMode == 1 && getSeatAdapterData().size() >= 1;
    }

    private boolean isDoubleLinkModeAndUpdate() {
        return this.currentLinkMode == 2 && getSeatAdapterData().size() >= 2;
    }

    private boolean isUserByDoubleLinkMode(String str) {
        return (!isDoubleLinkModeAndUpdate() || TextUtils.equals(getUserEntityByDoubleLinkMode().userId, str) == null) ? null : true;
    }

    private boolean isUserByDoubleLinkMode(int i) {
        return isDoubleLinkModeAndUpdate() && TextUtils.equals(getUserEntityByDoubleLinkMode().seat, String.valueOf(i)) != 0;
    }

    private boolean isUserByDoubleLinkModeFromUID(long j) {
        return (isDoubleLinkModeAndUpdate() && getUserEntityByDoubleLinkMode().rtcUid == j) ? 1 : 0;
    }

    private boolean isAnchorByDoubleLinkMode(String str) {
        return (!isDoubleLinkModeAndUpdate() || TextUtils.equals(getAnchorEntityByDoubleLinkMode().userId, str) == null) ? null : true;
    }

    public YYLinkApplyEntity getUserEntityByDoubleLinkMode() {
        return getSeatAdapterData().size() > 1 ? getAdapterEntityItem(1) : null;
    }

    public YYLinkApplyEntity getAnchorEntityByDoubleLinkMode() {
        return getAdapterEntityItem(0);
    }

    public void updateUserRole(final String str, final String str2) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$716-Co4FN2CPMQ1DbH4o6QNf1zU(str, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().role = str2;
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateUserRole$8(String str, String str2, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.role = str2;
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateUserGuardType(final String str, final String str2) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$ze7YMF2x58_EqJBltXnImkdI93I(str, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().guardType = str2;
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateUserGuardType$9(String str, String str2, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.guardType = str2;
            }
        }
        return Boolean.valueOf(true);
    }

    public void updateUserNobility(final String str, final int i) {
        Observable.just(getSeatAdapterData()).map(new -$$Lambda$YYLinkSeatListView$1eMJ9ZjbZHjsV3OZGyEEA1nmYLA(str, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                YYLinkSeatListView.this.seatAdapter.notifyDataSetChanged();
                if (YYLinkSeatListView.this.isUserByDoubleLinkMode(str) != null) {
                    YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().nobilityType = i;
                }
            }
        });
    }

    static /* synthetic */ Boolean lambda$updateUserNobility$10(String str, int i, List list) throws Exception {
        for (YYLinkApplyEntity yYLinkApplyEntity : list) {
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.nobilityType = i;
            }
        }
        return Boolean.valueOf(true);
    }
}
