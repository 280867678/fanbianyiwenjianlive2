package com.wasai.apk.view.tab;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Point;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.app.FragmentPagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.SystemMessageBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.wasai.apk.view.tab.h */
/* loaded from: classes2.dex */
public class TabFragmentAdapter extends FragmentPagerAdapter {

    /* renamed from: c */
    private ViewPager f23470c;

    /* renamed from: d */
    private Activity f23471d;

    /* renamed from: e */
    private int f23472e = -1;

    /* renamed from: b */
    private SparseArray<Fragment> f23469b = new SparseArray<>();

    /* renamed from: a */
    private List<FragmentParam> f23468a = new ArrayList();

    @Override // android.support.p025v4.app.FragmentPagerAdapter, android.support.p025v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    public TabFragmentAdapter(FragmentManager jVar, ViewPager viewPager) {
        super(jVar);
        this.f23470c = viewPager;
    }

    public TabFragmentAdapter(FragmentManager jVar, ViewPager viewPager, Activity activity) {
        super(jVar);
        this.f23470c = viewPager;
        this.f23471d = activity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // android.support.p025v4.app.FragmentPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.support.p025v4.app.Fragment getItem(int r4) {
        /*
            r3 = this;
            android.util.SparseArray<android.support.v4.app.f> r0 = r3.f23469b
            java.lang.Object r0 = r0.get(r4)
            android.support.v4.app.f r0 = (android.support.p025v4.app.Fragment) r0
            if (r0 != 0) goto L_0x0067
            java.util.List<com.wasai.apk.view.tab.a> r1 = r3.f23468a     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            java.lang.Object r1 = r1.get(r4)     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            com.wasai.apk.view.tab.a r1 = (com.wasai.apk.view.tab.FragmentParam) r1     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            java.lang.Class r2 = r1.m3454b()     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            java.lang.Object r2 = r2.newInstance()     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            android.support.v4.app.f r2 = (android.support.p025v4.app.Fragment) r2     // Catch: InstantiationException -> 0x0038, IllegalAccessException -> 0x003d
            android.os.Bundle r0 = r1.m3452d()     // Catch: InstantiationException -> 0x0030, IllegalAccessException -> 0x0034
            if (r0 == 0) goto L_0x0029
            android.os.Bundle r0 = r1.m3452d()     // Catch: InstantiationException -> 0x0030, IllegalAccessException -> 0x0034
            r2.setArguments(r0)     // Catch: InstantiationException -> 0x0030, IllegalAccessException -> 0x0034
        L_0x0029:
            android.util.SparseArray<android.support.v4.app.f> r0 = r3.f23469b     // Catch: InstantiationException -> 0x0030, IllegalAccessException -> 0x0034
            r0.put(r4, r2)     // Catch: InstantiationException -> 0x0030, IllegalAccessException -> 0x0034
            r0 = r2
            goto L_0x0041
        L_0x0030:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L_0x0039
        L_0x0034:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L_0x003e
        L_0x0038:
            r1 = move-exception
        L_0x0039:
            r1.printStackTrace()
            goto L_0x0041
        L_0x003d:
            r1 = move-exception
        L_0x003e:
            r1.printStackTrace()
        L_0x0041:
            if (r0 == 0) goto L_0x0044
            goto L_0x0067
        L_0x0044:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.List<com.wasai.apk.view.tab.a> r2 = r3.f23468a
            java.lang.Object r4 = r2.get(r4)
            com.wasai.apk.view.tab.a r4 = (com.wasai.apk.view.tab.FragmentParam) r4
            java.lang.Class r4 = r4.m3454b()
            r1.append(r4)
            java.lang.String r4 = " newInstance failed!"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        L_0x0067:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.view.tab.TabFragmentAdapter.getItem(int):android.support.v4.app.f");
    }

    /* renamed from: a */
    public FragmentParam m3441a(int i) {
        return this.f23468a.get(i);
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public int getCount() {
        return this.f23468a.size();
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.f23468a.get(i).m3459a();
    }

    /* renamed from: a */
    public Fragment m3442a() {
        return m3429b(this.f23470c.getCurrentItem());
    }

    /* renamed from: b */
    public Fragment m3429b(int i) {
        return getItem(i);
    }

    /* renamed from: c */
    private void m3428c() {
        this.f23470c.setAdapter(this);
        this.f23470c.addOnPageChangeListener(new ViewPager.C0472j() { // from class: com.wasai.apk.view.tab.h.1
            @Override // android.support.p025v4.view.ViewPager.C0472j, android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                TabFragmentAdapter.this.m3427c(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3427c(int i) {
        if (this.f23472e != i) {
            if (i == 0 && this.f23471d != null) {
                m3426d();
            }
            Fragment b = m3429b(i);
            int i2 = this.f23472e;
            if (i2 >= 0) {
                Fragment b2 = m3429b(i2);
                if (b2 instanceof BaseFragment) {
                    ((BaseFragment) b2).setSelected(false);
                }
            }
            if (b instanceof BaseFragment) {
                ((BaseFragment) b).setSelected(true);
            }
            this.f23472e = i;
            this.f23470c.setCurrentItem(this.f23472e);
        }
    }

    /* renamed from: a */
    public void m3439a(int i, FragmentParam... aVarArr) {
        if (aVarArr != null) {
            m3440a(i, Arrays.asList(aVarArr));
        }
    }

    /* renamed from: a */
    public void m3440a(int i, List<FragmentParam> list) {
        if (list != null) {
            this.f23468a.addAll(list);
        }
        m3428c();
        m3427c(i);
    }

    /* renamed from: a */
    public void m3431a(FragmentParam... aVarArr) {
        m3439a(0, aVarArr);
    }

    /* renamed from: d */
    private void m3426d() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m3430b());
        OkHttpUtils.m387e().m380a(ChatApi.f21908cX).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SystemMessageBean>>>() { // from class: com.wasai.apk.view.tab.h.2
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SystemMessageBean>> baseResponse, int i) {
                PageBean<SystemMessageBean> pageBean;
                final List<SystemMessageBean> list;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (pageBean = baseResponse.m_object) != null && (list = pageBean.data) != null && list.size() > 0 && !TextUtils.isEmpty(list.get(0).t_message_content) && TabFragmentAdapter.this.f23471d != null) {
                    TabFragmentAdapter.this.f23471d.runOnUiThread(new Runnable() { // from class: com.wasai.apk.view.tab.h.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TabFragmentAdapter.this.m3436a((SystemMessageBean) list.get(0));
                        }
                    });
                }
            }
        });
    }

    /* renamed from: b */
    public String m3430b() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3436a(SystemMessageBean systemMessageBean) {
        Dialog dialog = new Dialog(this.f23471d, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.f23471d).inflate(R.layout.dialog_notice_layout, (ViewGroup) null);
        m3437a(inflate, dialog, systemMessageBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        this.f23471d.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        if (!this.f23471d.isFinishing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m3437a(View view, final Dialog dialog, final SystemMessageBean systemMessageBean) {
        TextView textView = (TextView) view.findViewById(R.id.des_tv);
        if (systemMessageBean != null && !TextUtils.isEmpty(systemMessageBean.t_message_content)) {
            textView.setText(systemMessageBean.t_message_content);
        }
        ((TextView) view.findViewById(R.id.title_tv)).setText(this.f23471d.getString(R.string.new_notice_des));
        ((TextView) view.findViewById(R.id.read_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.view.tab.h.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SystemMessageBean systemMessageBean2 = systemMessageBean;
                if (systemMessageBean2 == null || TextUtils.isEmpty(String.valueOf(systemMessageBean2.t_id))) {
                    ToastUtil.m3822a(TabFragmentAdapter.this.f23471d, (int) R.string.fail_one);
                } else {
                    TabFragmentAdapter.this.m3438a(dialog, String.valueOf(systemMessageBean.t_id));
                }
            }
        });
        ((TextView) view.findViewById(R.id.click_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.view.tab.h.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3438a(final Dialog dialog, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m3430b());
        hashMap.put("messageId", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21909cY).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.view.tab.h.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    TabFragmentAdapter.this.f23471d.runOnUiThread(new Runnable() { // from class: com.wasai.apk.view.tab.h.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            dialog.dismiss();
                            ToastUtil.m3822a(TabFragmentAdapter.this.f23471d, (int) R.string.fail_one);
                        }
                    });
                } else if (TabFragmentAdapter.this.f23471d != null) {
                    TabFragmentAdapter.this.f23471d.runOnUiThread(new Runnable() { // from class: com.wasai.apk.view.tab.h.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            dialog.dismiss();
                        }
                    });
                }
            }
        });
    }
}
