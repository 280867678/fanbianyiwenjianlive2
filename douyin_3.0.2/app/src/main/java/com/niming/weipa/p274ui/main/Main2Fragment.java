package com.niming.weipa.p274ui.main;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import com.blankj.utilcode.util.LogUtils;
import com.flyco.tablayout.CommonTabLayout;
import com.flyco.tablayout.p155a.CustomTabEntity;
import com.flyco.tablayout.p155a.OnTabSelectListener;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.ClickUtils;
import com.niming.framework.p267a.EventUtils;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.TabEntity;
import com.niming.weipa.p274ui.focus_on.FocusOnFragment;
import com.niming.weipa.p274ui.profile.Profile3Fragment;
import com.niming.weipa.p274ui.search.fragment.FindFragment;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.ui.main.Main2Fragment */
/* loaded from: classes2.dex */
public class Main2Fragment extends AbstractC4808a {
    @BindView(R.id.container)
    FrameLayout container;

    /* renamed from: j */
    private String[] f28127j;

    /* renamed from: k */
    private ArrayList<CustomTabEntity> f28128k = new ArrayList<>();

    /* renamed from: l */
    private Fragment f28129l;

    /* renamed from: m */
    private int f28130m;
    @BindView(R.id.tab)
    CommonTabLayout tab;
    @BindView(R.id.viewBottom)
    View viewBottom;
    @BindView(R.id.viewTop)
    View viewTop;

    /* renamed from: b */
    private void m7656b(String str) {
    }

    /* renamed from: c */
    private void m7655c(int i) {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_main_2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    public static Main2Fragment m7654s() {
        Bundle bundle = new Bundle();
        Main2Fragment main2Fragment = new Main2Fragment();
        main2Fragment.setArguments(bundle);
        return main2Fragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f28127j = new String[]{"首頁", "推薦", "搜索", "我的"};
        this.container.bringToFront();
        int i = 0;
        while (true) {
            String[] strArr = this.f28127j;
            if (i < strArr.length) {
                this.f28128k.add(new TabEntity(strArr[i]));
                i++;
            } else {
                this.tab.setTabData(this.f28128k);
                this.tab.setOnTabSelectListener(new OnTabSelectListener() { // from class: com.niming.weipa.ui.main.Main2Fragment.1
                    @Override // com.flyco.tablayout.p155a.OnTabSelectListener
                    /* renamed from: a */
                    public void mo7652a(int i2) {
                        Main2Fragment.this.m7659a(i2);
                        LogUtils.m27671b("onTabSelect");
                    }

                    @Override // com.flyco.tablayout.p155a.OnTabSelectListener
                    /* renamed from: b */
                    public void mo7651b(int i2) {
                        if (ClickUtils.m9801b().m9800c() && i2 == 0) {
                            LogUtils.m27671b("onTabReselect  isDoubleClick");
                            EventUtils.m9790c(new NoticeEvent(4));
                        }
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7659a(int i) {
        m7657b(i);
        m7655c(i);
        for (int i2 = 0; i2 < this.tab.getTabCount(); i2++) {
            if (i == i2) {
                this.tab.setTextsize(17.0f);
            } else {
                this.tab.setTextsize(16.0f);
            }
        }
        EventUtils.m9790c(new RefreshEvent(1, Integer.valueOf(i)));
    }

    /* renamed from: b */
    private void m7657b(int i) {
        Fragment fragment;
        this.f28130m = i;
        FragmentTransaction a = getChildFragmentManager().mo33999a();
        EventUtils.m9790c(new NoticeEvent(1, Integer.valueOf(i)));
        switch (i) {
            case 0:
                fragment = getChildFragmentManager().mo33966a("VideoFragment2");
                if (fragment == null) {
                    fragment = VideoFragment.f28163q.m7569a();
                    a.m33850a(R.id.container, fragment, "VideoFragment2");
                } else {
                    a.mo33835c(fragment);
                }
                m7656b("FocusOnFragment");
                break;
            case 1:
                fragment = getChildFragmentManager().mo33966a("FocusOnFragment");
                if (fragment != null) {
                    LogUtils.m27671b("FocusOnFragment is " + fragment.getTag());
                    a.mo33835c(fragment);
                    break;
                } else {
                    LogUtils.m27671b("FocusOnFragment is null");
                    fragment = FocusOnFragment.f27534j.m8309a();
                    a.m33850a(R.id.container, fragment, "FocusOnFragment");
                    break;
                }
            case 2:
                fragment = getChildFragmentManager().mo33966a("FindFragment");
                if (fragment == null) {
                    fragment = FindFragment.f28538q.m7007a();
                    a.m33850a(R.id.container, fragment, "FindFragment");
                } else {
                    a.mo33835c(fragment);
                }
                m7656b("FocusOnFragment");
                break;
            case 3:
                fragment = getChildFragmentManager().mo33966a("Profile3Fragment");
                if (fragment == null) {
                    fragment = Profile3Fragment.f28206H.m7466a();
                    a.m33850a(R.id.container, fragment, "Profile3Fragment");
                } else {
                    a.mo33835c(fragment);
                }
                ((Profile3Fragment) fragment).m7513S();
                m7656b("FocusOnFragment");
                break;
            default:
                fragment = null;
                break;
        }
        Fragment fragment2 = this.f28129l;
        if (fragment2 != null) {
            a.mo33838b(fragment2);
        }
        this.f28129l = fragment;
        a.mo33825h();
    }

    /* renamed from: t */
    public int m7653t() {
        Fragment fragment = this.f28129l;
        if (fragment instanceof VideoFragment) {
            return ((VideoFragment) fragment).m7603B();
        }
        return 1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        bundle.putInt("lastShowFragmentIndex", this.f28130m);
        super.onSaveInstanceState(bundle);
        LogUtils.m27672b("niming", "====onSaveInstanceState:" + bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(@Nullable Bundle bundle) {
        super.onViewStateRestored(bundle);
        LogUtils.m27672b("niming", "====onViewStateRestored:" + bundle);
        if (bundle != null) {
            this.f28130m = bundle.getInt("lastShowFragmentIndex");
            m7657b(this.f28130m);
            return;
        }
        m7657b(this.f28130m);
    }
}
