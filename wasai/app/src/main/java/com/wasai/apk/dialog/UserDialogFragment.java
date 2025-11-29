package com.wasai.apk.dialog;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentStatePagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.SendBean;
import com.wasai.apk.fragment.OnLineFragment;
import com.wasai.apk.fragment.TotalSendFragment;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class UserDialogFragment extends DialogFragment implements View.OnClickListener {

    /* renamed from: a */
    TextView f22139a;

    /* renamed from: b */
    TextView f22140b;

    /* renamed from: c */
    View f22141c;

    /* renamed from: d */
    TextView f22142d;

    /* renamed from: e */
    TextView f22143e;

    /* renamed from: f */
    View f22144f;

    /* renamed from: g */
    ViewPager f22145g;

    /* renamed from: h */
    private final int f22146h = 0;

    /* renamed from: i */
    private final int f22147i = 1;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_online_user_layout, viewGroup, false);
        m4302a(inflate);
        return inflate;
    }

    /* renamed from: a */
    private void m4302a(View view) {
        this.f22139a = (TextView) view.findViewById(R.id.total_tv);
        this.f22140b = (TextView) view.findViewById(R.id.total_big_tv);
        this.f22141c = view.findViewById(R.id.total_v);
        this.f22142d = (TextView) view.findViewById(R.id.online_tv);
        this.f22143e = (TextView) view.findViewById(R.id.online_big_tv);
        this.f22144f = view.findViewById(R.id.online_v);
        this.f22145g = (ViewPager) view.findViewById(R.id.content_vp);
        ((FrameLayout) view.findViewById(R.id.total_fl)).setOnClickListener(this);
        ((FrameLayout) view.findViewById(R.id.online_fl)).setOnClickListener(this);
        Bundle arguments = getArguments();
        TotalSendFragment totalSendFragment = new TotalSendFragment();
        totalSendFragment.setArguments(arguments);
        OnLineFragment onLineFragment = new OnLineFragment();
        onLineFragment.setArguments(arguments);
        totalSendFragment.setOnItemClickListener(new TotalSendFragment.AbstractC5908a() { // from class: com.wasai.apk.dialog.UserDialogFragment.1
            @Override // com.wasai.apk.fragment.TotalSendFragment.AbstractC5908a
            /* renamed from: a */
            public void mo4092a(SendBean sendBean) {
                Bundle bundle = new Bundle();
                bundle.putInt("actor_id", sendBean.t_id);
                UserInfoDialogFragment userInfoDialogFragment = new UserInfoDialogFragment();
                userInfoDialogFragment.setArguments(bundle);
                if (UserDialogFragment.this.getFragmentManager() != null) {
                    userInfoDialogFragment.show(UserDialogFragment.this.getFragmentManager(), "tag");
                }
                UserDialogFragment.this.dismiss();
            }
        });
        onLineFragment.setOnItemClickListener(new OnLineFragment.AbstractC5866a() { // from class: com.wasai.apk.dialog.UserDialogFragment.2
            @Override // com.wasai.apk.fragment.OnLineFragment.AbstractC5866a
            /* renamed from: a */
            public void mo4123a(SendBean sendBean) {
                Bundle bundle = new Bundle();
                bundle.putInt("actor_id", sendBean.t_id);
                UserInfoDialogFragment userInfoDialogFragment = new UserInfoDialogFragment();
                userInfoDialogFragment.setArguments(bundle);
                if (UserDialogFragment.this.getFragmentManager() != null) {
                    userInfoDialogFragment.show(UserDialogFragment.this.getFragmentManager(), "tag");
                }
                UserDialogFragment.this.dismiss();
            }
        });
        final ArrayList arrayList = new ArrayList();
        arrayList.add(0, totalSendFragment);
        arrayList.add(1, onLineFragment);
        this.f22145g.setAdapter(new FragmentStatePagerAdapter(getChildFragmentManager()) { // from class: com.wasai.apk.dialog.UserDialogFragment.3
            @Override // android.support.p025v4.app.FragmentStatePagerAdapter
            /* renamed from: a */
            public Fragment mo4300a(int i) {
                return (Fragment) arrayList.get(i);
            }

            @Override // android.support.p025v4.view.PagerAdapter
            public int getCount() {
                return arrayList.size();
            }
        });
        this.f22145g.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.dialog.UserDialogFragment.4
            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                UserDialogFragment.this.m4303a(i, true);
            }
        });
        this.f22145g.setOffscreenPageLimit(2);
    }

    @Override // android.support.p025v4.app.DialogFragment, android.support.p025v4.app.Fragment
    public void onStart() {
        WindowManager windowManager;
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (getActivity() != null && (windowManager = getActivity().getWindowManager()) != null) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.width = -1;
                window.setAttributes(attributes);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.online_fl) {
            m4303a(1, false);
        } else if (id == R.id.total_fl) {
            m4303a(0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4303a(int i, boolean z) {
        if (i == 0) {
            if (this.f22141c.getVisibility() != 0) {
                if (!z) {
                    this.f22145g.setCurrentItem(0);
                }
                this.f22139a.setVisibility(8);
                this.f22140b.setVisibility(0);
                this.f22141c.setVisibility(0);
                this.f22142d.setVisibility(0);
                this.f22143e.setVisibility(8);
                this.f22144f.setVisibility(8);
            }
        } else if (i == 1 && this.f22144f.getVisibility() != 0) {
            if (!z) {
                this.f22145g.setCurrentItem(1);
            }
            this.f22142d.setVisibility(8);
            this.f22143e.setVisibility(0);
            this.f22144f.setVisibility(0);
            this.f22139a.setVisibility(0);
            this.f22140b.setVisibility(8);
            this.f22141c.setVisibility(8);
        }
    }
}
