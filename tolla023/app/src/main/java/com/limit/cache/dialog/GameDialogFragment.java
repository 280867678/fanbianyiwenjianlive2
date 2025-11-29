package com.limit.cache.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.dialog.AbsDialogFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.adapter.GameTabAdapter;
import com.limit.cache.bean.ObGameData;
import com.limit.cache.bean.OnObRegSuccess;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5495s;
import com.limit.cache.p346h.C5665h0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.fragment.GameImgFragment;
import com.limit.cache.p348ui.page.login.LoginObActivity;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p430s.C7512l;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class GameDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    public static final C5513a f23243a = new C5513a(null);

    /* renamed from: b */
    private Activity f23244b;

    /* renamed from: c */
    private final ArrayList<Fragment> f23245c = new ArrayList<>();

    /* renamed from: d */
    private final ArrayList<String> f23246d = new ArrayList<>();

    /* renamed from: com.limit.cache.dialog.GameDialogFragment$a */
    /* loaded from: classes.dex */
    public static final class C5513a {
        private C5513a() {
        }

        public /* synthetic */ C5513a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final GameDialogFragment m8115a(String str, ArrayList<ObGameData> arrayList) {
            C7603l.m1980e(str, "code");
            C7603l.m1980e(arrayList, "info");
            GameDialogFragment gameDialogFragment = new GameDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("code", str);
            bundle.putParcelableArrayList("obGameList", arrayList);
            C7487r c7487r = C7487r.f29901a;
            gameDialogFragment.setArguments(bundle);
            return gameDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.GameDialogFragment$b */
    /* loaded from: classes.dex */
    public static final class C5514b extends AbstractC7605m implements AbstractC7578l<C5665h0, C7487r> {

        /* renamed from: b */
        final /* synthetic */ GameTabAdapter f23247b;

        /* renamed from: c */
        final /* synthetic */ GameDialogFragment f23248c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.dialog.GameDialogFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5515a extends AbstractC7605m implements AbstractC7578l<Integer, C7487r> {

            /* renamed from: b */
            final /* synthetic */ GameTabAdapter f23249b;

            /* renamed from: c */
            final /* synthetic */ GameDialogFragment f23250c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5515a(GameTabAdapter gameTabAdapter, GameDialogFragment gameDialogFragment) {
                super(1);
                this.f23249b = gameTabAdapter;
                this.f23250c = gameDialogFragment;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Integer num) {
                m8113d(num.intValue());
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m8113d(int i) {
                this.f23249b.m8720b(i);
                this.f23249b.notifyDataSetChanged();
                C1498z.f6887a.m21612i("home_ob_dialog", "", (String) this.f23250c.f23246d.get(i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5514b(GameTabAdapter gameTabAdapter, GameDialogFragment gameDialogFragment) {
            super(1);
            this.f23247b = gameTabAdapter;
            this.f23248c = gameDialogFragment;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5665h0 c5665h0) {
            m8114d(c5665h0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m8114d(C5665h0 c5665h0) {
            C7603l.m1980e(c5665h0, "$this$addOnPageChangeListener");
            c5665h0.m7669a(new C5515a(this.f23247b, this.f23248c));
        }
    }

    /* renamed from: M */
    private final void m8120M() {
        UserInfo m15538h;
        this.f23246d.clear();
        this.f23245c.clear();
        Bundle arguments = getArguments();
        View view = null;
        String string = arguments == null ? null : arguments.getString("code");
        Bundle arguments2 = getArguments();
        ArrayList<ObGameData> parcelableArrayList = arguments2 == null ? null : arguments2.getParcelableArrayList("obGameList");
        C7603l.m1982c(parcelableArrayList);
        C7603l.m1981d(parcelableArrayList, "arguments?.getParcelableArrayList<ObGameData>(\"obGameList\")!!");
        C5495s.f23187a.m8198b(parcelableArrayList);
        for (ObGameData obGameData : parcelableArrayList) {
            this.f23246d.add(obGameData.getName());
            this.f23245c.add(GameImgFragment.f23614c.m7530a(obGameData.getType(), obGameData.getSub()));
        }
        ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
        int i = 0;
        if (((applicationC5437b == null || (m15538h = applicationC5437b.m15538h()) == null || m15538h.getBind_ob() != 0) ? false : true) || ApplicationC5437b.f23061h.m15534l()) {
            View view2 = getView();
            ((ImageButton) (view2 == null ? null : view2.findViewById(R$id.btnLogin))).setVisibility(0);
        } else {
            View view3 = getView();
            ((ImageButton) (view3 == null ? null : view3.findViewById(R$id.btnLogin))).setVisibility(8);
        }
        final Context context = this.mContext;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.limit.cache.dialog.GameDialogFragment$init$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: v */
            public boolean mo5423v() {
                return false;
            }
        };
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        final GameTabAdapter gameTabAdapter = new GameTabAdapter(R.layout.img_layout, parcelableArrayList);
        View view5 = getView();
        ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.recyclerView))).setAdapter(gameTabAdapter);
        gameTabAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view6, int i2) {
                GameDialogFragment.m8119O(GameTabAdapter.this, this, baseQuickAdapter, view6, i2);
            }
        });
        AbstractC0557j childFragmentManager = getChildFragmentManager();
        C7603l.m1981d(childFragmentManager, "childFragmentManager");
        C5414t c5414t = new C5414t(childFragmentManager, this.f23245c, this.f23246d);
        View view6 = getView();
        ((ViewPager) (view6 == null ? null : view6.findViewById(R$id.mViewPager))).setAdapter(c5414t);
        View view7 = getView();
        ((ViewPager) (view7 == null ? null : view7.findViewById(R$id.mViewPager))).setOffscreenPageLimit(this.f23246d.size());
        for (Object obj : parcelableArrayList) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            if (C7603l.m1984a(((ObGameData) obj).getCode(), string)) {
                View view8 = getView();
                ((ViewPager) (view8 == null ? null : view8.findViewById(R$id.mViewPager))).setCurrentItem(i);
                gameTabAdapter.m8720b(i);
                gameTabAdapter.notifyDataSetChanged();
            }
            i = i2;
        }
        View view9 = getView();
        View findViewById = view9 == null ? null : view9.findViewById(R$id.mViewPager);
        C7603l.m1981d(findViewById, "mViewPager");
        C5677p.m7645a((ViewPager) findViewById, new C5514b(gameTabAdapter, this));
        View view10 = getView();
        if (view10 != null) {
            view = view10.findViewById(R$id.btnLogin);
        }
        ((ImageButton) view).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view11) {
                GameDialogFragment.m8118P(GameDialogFragment.this, view11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m8119O(GameTabAdapter gameTabAdapter, GameDialogFragment gameDialogFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(gameTabAdapter, "$adapter");
        C7603l.m1980e(gameDialogFragment, "this$0");
        gameTabAdapter.m8720b(i);
        gameTabAdapter.notifyDataSetChanged();
        View view2 = gameDialogFragment.getView();
        ((ViewPager) (view2 == null ? null : view2.findViewById(R$id.mViewPager))).setCurrentItem(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m8118P(GameDialogFragment gameDialogFragment, View view) {
        C7603l.m1980e(gameDialogFragment, "this$0");
        boolean m15534l = ApplicationC5437b.f23061h.m15534l();
        Activity activity = gameDialogFragment.f23244b;
        if (m15534l) {
            C5477j.m8341B(activity);
        } else {
            C5477j.m8322U(activity, LoginObActivity.class);
        }
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_game;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        C7603l.m1980e(activity, "activity");
        super.onAttach(activity);
        this.f23244b = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_game, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshBtn(OnObRegSuccess onObRegSuccess) {
        C7603l.m1980e(onObRegSuccess, "ev");
        View view = getView();
        ((ImageButton) (view == null ? null : view.findViewById(R$id.btnLogin))).setVisibility(8);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        View view = getView();
        ((ImageButton) (view == null ? null : view.findViewById(R$id.btnLogin))).setVisibility(ApplicationC5437b.f23061h.m15534l() ? 0 : 8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        C8162c.m177c().m164p(this);
        m8120M();
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        C7603l.m1980e(window, "window");
        Context context = getContext();
        Object systemService = context == null ? null : context.getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.height = (displayMetrics.heightPixels / 2) + IjkMediaCodecInfo.RANK_SECURE;
        attributes.gravity |= 80;
        attributes.windowAnimations = R.style.bottomDialog;
        window.setAttributes(attributes);
    }
}
