package com.slzhibo.library.ui.activity.live;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.activity.live.SLLiveFragment.OnFragmentInteractionListener;
import com.slzhibo.library.ui.presenter.SLLivePresenter;
import com.slzhibo.library.ui.view.widget.CustomVerticalViewPager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import com.yanzhenjie.permission.Permission;
import java.util.ArrayList;
import java.util.List;

public class SLLiveActivity extends BaseActivity<BasePresenter> implements OnFragmentInteractionListener {
    private String liveEnterWay;
    private LiveEntity liveInfoItem;
    private FrameLayout mFragmentContainer;
    private FragmentManager mFragmentManager;
    private boolean mIsFirstLoading = false;
    private ArrayList<LiveEntity> mLiveList;
    private int mLiveListPosition = -1;
    private PagerAdapter mPagerAdapter;
    private RelativeLayout mRoomContainer;
    private SLLiveFragment mSlLiveFragment;
    private CustomVerticalViewPager mViewPager;
    private int mViewPagerCurrentPosition;
    private int mViewPagerLastPosition = -1;
    private String uploadDataEnterSource;

    private class PagerAdapter extends androidx.viewpager.widget.PagerAdapter {
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private PagerAdapter() {
        }

        public int getCount() {
            if (SLLiveActivity.this.mLiveList.isEmpty()) {
                return 1;
            }
            return SLLiveActivity.this.mLiveList.size() == 1 ? 1 : Integer.MAX_VALUE;
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fq_view_room_item, null);
            inflate.setId(i);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.anchor_img);
            if (SLLiveActivity.this.mLiveList.size() > 0) {
                i = SLLiveActivity.this.getCurrentItem(i);
                if (i != 0) {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.mContext, imageView, TextUtils.isEmpty(i.liveCoverUrl) ? i.avatar : i.liveCoverUrl, R.drawable.fq_shape_default_cover_bg);
                } else {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.mContext, imageView, null, R.drawable.fq_shape_default_cover_bg);
                }
            }
            viewGroup.addView(inflate);
            return inflate;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(viewGroup.findViewById(i));
        }
    }

    protected SLLivePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_sl_live;
    }

    public void onCreate(@Nullable Bundle bundle) {
        this.mLiveList = LiveManagerUtils.getInstance().getLiveList();
        this.liveInfoItem = LiveManagerUtils.getInstance().getCurrentLiveItem();
        this.mLiveListPosition = LiveManagerUtils.getInstance().getCurrentLivePosition();
        this.liveEnterWay = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        this.uploadDataEnterSource = getIntent().getStringExtra(ConstantUtils.RESULT_ENTER_SOURCE);
        super.onCreate(bundle);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    public void initView(Bundle bundle) {
        setTitle(getString(R.string.fq_title_user_watch_live));
        this.mRoomContainer = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.fq_view_room_container, null);
        this.mFragmentContainer = (FrameLayout) this.mRoomContainer.findViewById(R.id.fragment_container);
        this.mViewPager = (CustomVerticalViewPager) findViewById(R.id.view_pager);
        this.mSlLiveFragment = SLLiveFragment.newInstance(this.liveInfoItem, this.liveEnterWay, this.uploadDataEnterSource);
        this.mFragmentManager = getSupportFragmentManager();
        this.mPagerAdapter = new PagerAdapter();
        this.mViewPager.setOnPageChangeListener(new SimpleOnPageChangeListener() {
            public void onPageScrolled(int i, float f, int i2) {
                SLLiveActivity.this.mViewPagerCurrentPosition = i;
            }
        });
        this.mViewPager.setPageTransformer(false, new -$$Lambda$SLLiveActivity$0W_ocK2RC2m1CilK-5Qv64Xv8VQ());
        this.mViewPager.setAdapter(this.mPagerAdapter);
        if (this.mLiveList.size() > 1) {
            this.mViewPager.setCurrentItem((this.mLiveList.size() * 1000) + this.mLiveListPosition);
        }
        initPermission();
    }

    public /* synthetic */ void lambda$initView$0$SLLiveActivity(View view, float f) {
        ViewGroup viewGroup = (ViewGroup) view;
        if (f < 0.0f && viewGroup.getId() != this.mViewPagerCurrentPosition) {
            View findViewById = viewGroup.findViewById(R.id.room_container);
            if (!(findViewById == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
                Fragment fragment = this.mSlLiveFragment;
                if (fragment != null && fragment.isAdded()) {
                    this.mSlLiveFragment.onFragmentPageChangeListener();
                }
                ((ViewGroup) findViewById.getParent()).removeView(findViewById);
            }
        }
        int id = viewGroup.getId();
        int i = this.mViewPagerCurrentPosition;
        if (id == i && f == 0.0f && i != this.mViewPagerLastPosition) {
            if (!(this.mRoomContainer.getParent() == null || (this.mRoomContainer.getParent() instanceof ViewGroup) == null)) {
                ((ViewGroup) this.mRoomContainer.getParent()).removeView(this.mRoomContainer);
            }
            loadVideoAndChatRoom(viewGroup, this.mViewPagerCurrentPosition);
        }
    }

    private void loadVideoAndChatRoom(ViewGroup viewGroup, int i) {
        if (!this.mIsFirstLoading) {
            this.mFragmentManager.beginTransaction().add(this.mFragmentContainer.getId(), this.mSlLiveFragment).commitAllowingStateLoss();
            this.mIsFirstLoading = true;
        } else if (this.mLiveList.size() > 0) {
            this.mSlLiveFragment.resetLiveRoom(getCurrentItem(i), "1");
        }
        viewGroup.addView(this.mRoomContainer);
        this.mViewPagerLastPosition = i;
    }

    public void onNetChangeListener(int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = -1;
        if (r2 == r0) goto L_0x000a;
    L_0x0003:
        if (r2 == 0) goto L_0x0006;
    L_0x0005:
        goto L_0x001b;
    L_0x0006:
        r1.showMobileNetDialog();	 Catch:{ Exception -> 0x001b }
        goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x000a:
        r2 = r1.mSlLiveFragment;	 Catch:{ Exception -> 0x001b }
        if (r2 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x000e:
        r2 = r1.mSlLiveFragment;	 Catch:{ Exception -> 0x001b }
        r2 = r2.isAdded();	 Catch:{ Exception -> 0x001b }
        if (r2 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x0016:
        r2 = r1.mSlLiveFragment;	 Catch:{ Exception -> 0x001b }
        r2.onNetNone();	 Catch:{ Exception -> 0x001b }
    L_0x001b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveActivity.onNetChangeListener(int):void");
    }

    private void showMobileNetDialog() {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_MOBIE_TIP, false)) {
            Fragment fragment = this.mSlLiveFragment;
            if (fragment != null && fragment.isAdded()) {
                this.mSlLiveFragment.on4G();
            }
        } else if (!BaseActivity.hasRemindTraffic) {
            BaseActivity.hasRemindTraffic = true;
            showToast(R.string.fq_mobile_tip);
        }
    }

    private int formatLiveListPosition(int i) {
        return (i < 0 || i >= this.mLiveList.size()) ? 0 : i;
    }

    private LiveEntity getCurrentItem(int i) {
        ArrayList arrayList = this.mLiveList;
        return (LiveEntity) arrayList.get(formatLiveListPosition(i % arrayList.size()));
    }

    private void initPermission() {
        PermissionX.init(this).permissions(new String[]{Permission.RECORD_AUDIO}).request(new RequestCallback() {
            public void onResult(boolean z, List<String> list, List<String> list2) {
            }
        });
    }

    public void setViewPagerScroll(boolean z) {
        this.mViewPager.setScroll(z);
    }

    public void updateLiveRoomInfo() {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle(), new ResultCallBack<List<LiveEntity>>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(List<LiveEntity> list) {
                SLLiveActivity.this.mLiveList = new ArrayList(list);
                SLLiveActivity.this.mPagerAdapter.notifyDataSetChanged();
            }
        });
    }
}
