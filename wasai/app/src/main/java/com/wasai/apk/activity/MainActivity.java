package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.content.FileProvider;
import android.support.p025v4.view.ViewPager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import butterknife.BindView;
import cn.jpush.android.api.JPushInterface;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.ext.message.TIMConversationExt;
import com.tencent.imsdk.ext.message.TIMManagerExt;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.DownloadBean;
import com.wasai.apk.bean.UnReadBean;
import com.wasai.apk.bean.UnReadMessageBean;
import com.wasai.apk.bean.UpdateBean;
import com.wasai.apk.dialog.CloseYoungModeDialog;
import com.wasai.apk.dialog.FreeImDialog;
import com.wasai.apk.dialog.SetYoungModeDialog;
import com.wasai.apk.fragment.FindFragment;
import com.wasai.apk.fragment.HomeFragment;
import com.wasai.apk.fragment.MessageFragment2;
import com.wasai.apk.fragment.MineFragment;
import com.wasai.apk.fragment.RankGroupFragment;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.IMFilterHelper;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.MessageHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.MainMineTabViewHolder;
import com.wasai.apk.view.tab.MainMsgTabViewHolder;
import com.wasai.apk.view.tab.MainTabViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class MainActivity extends BaseActivity implements TIMMessageListener {
    private boolean isSoundPlaying;
    @BindView
    ViewPager mContentVp;
    private int mSoundId;
    private SoundPool mSoundPool;
    private int mSystemMessageCount;
    MainMineTabViewHolder mainMineTabViewHolder;
    MainMsgTabViewHolder mainMsgTabViewHolder;
    AbstractC5039a onClearListener;
    @BindView
    TabPagerLayout tabPagerLayout;
    private UnReadBean<UnReadMessageBean> unReadBean;
    private OnCommonListener<UnReadBean<UnReadMessageBean>> unReadBeanOnCommonListener;
    Handler handler = new Handler(Looper.getMainLooper());
    Runnable messageRun = new Runnable() { // from class: com.wasai.apk.activity.MainActivity.11
        @Override // java.lang.Runnable
        public void run() {
            MainActivity mainActivity = MainActivity.this;
            mainActivity.dealMessageCount(mainActivity.mSystemMessageCount);
        }
    };

    /* renamed from: com.wasai.apk.activity.MainActivity$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5039a {
        /* renamed from: a */
        void mo4128a();
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_main);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        checkPermission();
        initIm();
        initViewPager();
        checkUpdate();
        startLocation();
        IMFilterHelper.m4432a().m4429b();
        AppManager.m4489h().m4483n();
        new FreeImDialog(this).show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (JPushInterface.isPushStopped(getApplicationContext())) {
            JPushInterface.resumePush(getApplicationContext());
        }
    }

    private void initIm() {
        TIMManager.getInstance().addMessageListener(this);
        String b = SharedPreferenceHelper.m4346b(this.mContext);
        if (TextUtils.isEmpty(b) || !b.equals(getUserId())) {
            JPushInterface.setAlias(this.mContext, 1, getUserId());
        }
    }

    private void initViewPager() {
        TabFragmentAdapter hVar = new TabFragmentAdapter(getSupportFragmentManager(), this.mContentVp, this);
        FragmentParamBuilder a = FragmentParamBuilder.m3451a().m3448a(MessageFragment2.class).m3447a(getString(R.string.main_message));
        MainMsgTabViewHolder eVar = new MainMsgTabViewHolder(this.tabPagerLayout);
        this.mainMsgTabViewHolder = eVar;
        FragmentParamBuilder a2 = FragmentParamBuilder.m3451a().m3448a(MineFragment.class).m3447a(getString(R.string.main_mine));
        MainMineTabViewHolder dVar = new MainMineTabViewHolder(this.tabPagerLayout);
        this.mainMineTabViewHolder = dVar;
        hVar.m3431a(FragmentParamBuilder.m3451a().m3448a(HomeFragment.class).m3447a(getString(R.string.home)).m3449a(new MainTabViewHolder(this.tabPagerLayout, R.drawable.selector_navigation_home_background)).m3445c(), FragmentParamBuilder.m3451a().m3448a(FindFragment.class).m3447a(getString(R.string.main_live)).m3449a(new MainTabViewHolder(this.tabPagerLayout, R.drawable.selector_navigation_live)).m3445c(), FragmentParamBuilder.m3451a().m3448a(RankGroupFragment.class).m3447a(getString(R.string.main_rank)).m3449a(new MainTabViewHolder(this.tabPagerLayout, R.drawable.selector_navigation_home_top)).m3445c(), a.m3449a(eVar).m3445c(), a2.m3449a(dVar).m3445c());
        this.tabPagerLayout.m3461a(this.mContentVp);
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && Build.VERSION.SDK_INT >= 26) {
            boolean canRequestPackageInstalls = getPackageManager().canRequestPackageInstalls();
            File file = new File(Constant.f21967f, "chatNew.apk");
            if (file.exists() && canRequestPackageInstalls) {
                installApk(file);
            }
        }
    }

    protected void checkPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            ArrayList arrayList = new ArrayList();
            if (ActivityCompat.m24400b(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.CAMERA") != 0) {
                arrayList.add("android.permission.CAMERA");
            }
            if (ActivityCompat.m24400b(this, "android.permission.RECORD_AUDIO") != 0) {
                arrayList.add("android.permission.RECORD_AUDIO");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_PHONE_STATE") != 0) {
                arrayList.add("android.permission.READ_PHONE_STATE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            }
            if (arrayList.size() != 0) {
                ActivityCompat.m24857a(this, (String[]) arrayList.toArray(new String[0]), 100);
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        moveTaskToBack(false);
        return true;
    }

    private void checkUpdate() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21821aq).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UpdateBean>>() { // from class: com.wasai.apk.activity.MainActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<UpdateBean> baseResponse, int i) {
                UpdateBean updateBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (updateBean = baseResponse.m_object) != null) {
                    String str = updateBean.t_version;
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("1.1.6") && !"1.1.6".equals(str) && Integer.parseInt("1.1.6".replace(".", "")) < Integer.parseInt(str.replace(".", ""))) {
                        MainActivity.this.showUpdateDialog(updateBean);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpdateDialog(UpdateBean updateBean) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_update_layout, (ViewGroup) null);
        setUpdateDialogView(inflate, dialog, updateBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setUpdateDialogView(View view, final Dialog dialog, final UpdateBean updateBean) {
        String str;
        TextView textView = (TextView) view.findViewById(R.id.des_tv);
        String str2 = updateBean.t_version_depict;
        if (!TextUtils.isEmpty(str2)) {
            textView.setText(str2);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.title_tv);
        String str3 = updateBean.t_version;
        if (!TextUtils.isEmpty(str3)) {
            str = getResources().getString(R.string.new_version_des_one) + str3;
        } else {
            str = getString(R.string.new_version_des);
        }
        textView2.setText(str);
        ((TextView) view.findViewById(R.id.update_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.MainActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!TextUtils.isEmpty(updateBean.t_download_url)) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(updateBean.t_download_url));
                    MainActivity.this.startActivity(intent);
                    return;
                }
                ToastUtil.m3822a(MainActivity.this.getApplicationContext(), (int) R.string.get_download_url_fail_one);
            }
        });
        ((TextView) view.findViewById(R.id.click_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.MainActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MainActivity.this.getDownloadUrl();
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDownloadUrl() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21851bT).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<DownloadBean>>() { // from class: com.wasai.apk.activity.MainActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse<DownloadBean> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(MainActivity.this.getApplicationContext(), (int) R.string.get_download_url_fail);
                    return;
                }
                DownloadBean downloadBean = baseResponse.m_object;
                if (downloadBean == null || TextUtils.isEmpty(downloadBean.t_android_download)) {
                    ToastUtil.m3822a(MainActivity.this.getApplicationContext(), (int) R.string.get_download_url_fail);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(downloadBean.t_android_download));
                MainActivity.this.startActivity(intent);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(MainActivity.this.getApplicationContext(), (int) R.string.get_download_url_fail);
            }
        });
    }

    private void installApk(File file) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(268435456);
            Context applicationContext = getApplicationContext();
            Uri uriForFile = FileProvider.getUriForFile(applicationContext, getPackageName() + ".fileProvider", file);
            intent.addFlags(1);
            intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        } else {
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
        }
        startActivity(intent);
    }

    private void startLocation() {
        if (ActivityCompat.m24400b(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.m24400b(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            AMapLocationClient aMapLocationClient = new AMapLocationClient(getApplicationContext());
            AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            aMapLocationClientOption.setOnceLocation(true);
            aMapLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.wasai.apk.activity.MainActivity.7
                @Override // com.amap.api.location.AMapLocationListener
                public void onLocationChanged(AMapLocation aMapLocation) {
                    if (aMapLocation == null) {
                        return;
                    }
                    if (aMapLocation.getErrorCode() == 0) {
                        double latitude = aMapLocation.getLatitude();
                        double longitude = aMapLocation.getLongitude();
                        if (latitude > 0.0d && longitude > 0.0d) {
                            SharedPreferenceHelper.m4349a(MainActivity.this.getApplicationContext(), String.valueOf(latitude), String.valueOf(longitude));
                            MainActivity.this.uploadCode(latitude, longitude);
                            return;
                        }
                        return;
                    }
                    C6047k.m3851a("定位失败 :" + aMapLocation.getErrorCode() + ", errInfo:" + aMapLocation.getErrorInfo());
                }
            });
            aMapLocationClient.setLocationOption(aMapLocationClientOption);
            aMapLocationClient.startLocation();
            return;
        }
        C6047k.m3851a("地理位置没有权限:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadCode(double d, double d2) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("lat", String.valueOf(d));
        hashMap.put("lng", String.valueOf(d2));
        OkHttpUtils.m387e().m380a(ChatApi.f21875br).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.MainActivity.8
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    C6047k.m3851a("上传坐标成功");
                }
            }
        });
    }

    private void playMusicAndVibrate() {
        Vibrator vibrator;
        if (!this.isSoundPlaying) {
            this.isSoundPlaying = true;
            try {
                if (SharedPreferenceHelper.m4329f(getApplicationContext())) {
                    if (this.mSoundPool == null) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.mSoundPool = new SoundPool.Builder().setMaxStreams(5).setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build()).build();
                        } else {
                            this.mSoundPool = new SoundPool(5, 3, 8);
                        }
                        this.mSoundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.wasai.apk.activity.MainActivity.9
                            @Override // android.media.SoundPool.OnLoadCompleteListener
                            public void onLoadComplete(SoundPool soundPool, int i, int i2) {
                                if (MainActivity.this.mSoundPool != null && MainActivity.this.mSoundId > 0) {
                                    MainActivity.this.mSoundPool.play(MainActivity.this.mSoundId, 1.0f, 1.0f, 0, 0, 1.0f);
                                }
                            }
                        });
                        this.mSoundId = this.mSoundPool.load(getApplicationContext(), R.raw.new_message, 1);
                    } else if (this.mSoundId > 0) {
                        this.mSoundPool.play(this.mSoundId, 1.0f, 1.0f, 0, 0, 1.0f);
                    }
                }
                if (SharedPreferenceHelper.m4327g(getApplicationContext()) && (vibrator = (Vibrator) getApplicationContext().getSystemService("vibrator")) != null) {
                    vibrator.vibrate(400L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.handler.postDelayed(new Runnable() { // from class: com.wasai.apk.activity.MainActivity.10
                @Override // java.lang.Runnable
                public void run() {
                    MainActivity.this.isSoundPlaying = false;
                }
            }, 1000L);
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        C6047k.m3851a("主页面TIM 新消息");
        this.handler.removeCallbacks(this.messageRun);
        this.handler.postDelayed(this.messageRun, 500L);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            if (conversation != null && conversation.getType() == TIMConversationType.C2C && !TextUtils.isEmpty(conversation.getPeer()) && TextUtils.isDigitsOnly(conversation.getPeer())) {
                if (!z) {
                    z = !tIMMessage.isSelf();
                }
                arrayList.add(tIMMessage);
            }
        }
        if (arrayList.size() > 0 && z) {
            try {
                playMusicAndVibrate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        IMHelper.m4416b();
        try {
            showSetYoungMode();
            dealUnReadCount();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (this.mSoundPool != null) {
                this.mSoundPool.release();
                this.mSoundPool = null;
            }
            TIMManager.getInstance().removeMessageListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.unReadBeanOnCommonListener = null;
        this.onClearListener = null;
    }

    public void setUnReadBeanListener(OnCommonListener<UnReadBean<UnReadMessageBean>> aVar) {
        this.unReadBeanOnCommonListener = aVar;
        aVar.mo3663a(this.unReadBean);
    }

    public final void dealUnReadCount() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21880bw).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UnReadBean<UnReadMessageBean>>>() { // from class: com.wasai.apk.activity.MainActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<UnReadBean<UnReadMessageBean>> baseResponse, int i) {
                if (!MainActivity.this.isFinishing() && baseResponse != null) {
                    try {
                        if (baseResponse.m_istatus == 1) {
                            MainActivity.this.unReadBean = baseResponse.m_object;
                            if (MainActivity.this.unReadBeanOnCommonListener != null) {
                                MainActivity.this.unReadBeanOnCommonListener.mo3663a(MainActivity.this.unReadBean);
                            }
                            if (MainActivity.this.unReadBean != null) {
                                MainActivity.this.mSystemMessageCount = MainActivity.this.unReadBean.totalCount;
                                MainActivity.this.dealMessageCount(MainActivity.this.mSystemMessageCount);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealMessageCount(int i) {
        this.mainMsgTabViewHolder.m3443a(getTIMUnReadCount() + i);
    }

    public final void resetRedPot() {
        MessageHelper.m4386a(new OnCommonListener() { // from class: com.wasai.apk.activity.MainActivity.3
            @Override // com.wasai.apk.p431f.OnCommonListener
            /* renamed from: a */
            public void mo3663a(Object obj) {
                if (!MainActivity.this.isFinishing()) {
                    MainActivity.this.dealUnReadCount();
                }
            }
        });
    }

    private int getTIMUnReadCount() {
        int i = 0;
        try {
            List<TIMConversation> conversationList = TIMManagerExt.getInstance().getConversationList();
            if (conversationList != null && conversationList.size() > 0) {
                for (TIMConversation tIMConversation : conversationList) {
                    if (!TextUtils.isEmpty(tIMConversation.getPeer()) && TextUtils.isDigitsOnly(tIMConversation.getPeer()) && tIMConversation.getType() == TIMConversationType.C2C) {
                        i = (int) (i + new TIMConversationExt(tIMConversation).getUnreadMessageNum());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    private void showSetYoungMode() {
        CloseYoungModeDialog closeYoungModeDialog;
        CloseYoungModeDialog closeYoungModeDialog2;
        SetYoungModeDialog setYoungModeDialog;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (!SharedPreferenceHelper.m4317l(getApplicationContext())) {
            if (supportFragmentManager == null || (setYoungModeDialog = (SetYoungModeDialog) supportFragmentManager.mo24696a("SetYoungModeDialog")) == null || !setYoungModeDialog.isVisible()) {
                SharedPreferenceHelper.m4319k(getApplicationContext());
                new SetYoungModeDialog().show(getSupportFragmentManager(), "SetYoungModeDialog");
            }
        } else if (!TextUtils.isEmpty(SharedPreferenceHelper.m4315m(getApplicationContext()))) {
            if (supportFragmentManager == null || (closeYoungModeDialog2 = (CloseYoungModeDialog) supportFragmentManager.mo24696a("CloseYoungModeDialog")) == null || !closeYoungModeDialog2.isVisible()) {
                new CloseYoungModeDialog().show(getSupportFragmentManager(), "CloseYoungModeDialog");
            }
        } else if (supportFragmentManager != null && (closeYoungModeDialog = (CloseYoungModeDialog) supportFragmentManager.mo24696a("CloseYoungModeDialog")) != null && closeYoungModeDialog.isVisible()) {
            closeYoungModeDialog.dismiss();
        }
    }

    public void setClearListener(AbstractC5039a aVar) {
        this.onClearListener = aVar;
    }

    public AbstractC5039a getClearListener() {
        return this.onClearListener;
    }
}
