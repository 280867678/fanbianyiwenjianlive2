package com.limit.cache.p337d;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.just.agentweb.DefaultWebClient;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.MineBean;
import com.limit.cache.p343ui.page.mine.NoticeActivity;
import com.limit.cache.p343ui.page.mine.SettingsActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6520d;
import java.util.ArrayList;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.d.u */
/* loaded from: classes.dex */
public final class C5376u {

    /* renamed from: a */
    public static final C5376u f20772a = new C5376u();

    private C5376u() {
    }

    /* renamed from: e */
    private final ArrayList<MineBean> m23960e(Context context) {
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_notice);
        C7234l.m30616d(string, "context.getString(R.string.my_notice)");
        arrayList.add(new MineBean(string, 20, R.drawable.personal_icon_notice, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.my_customer);
        C7234l.m30616d(string2, "context.getString(R.string.my_customer)");
        arrayList.add(new MineBean(string2, 10, R.drawable.personal_icon_help, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }

    /* renamed from: f */
    private final ArrayList<MineBean> m23961f(Context context) {
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_notice);
        C7234l.m30616d(string, "context.getString(R.string.my_notice)");
        arrayList.add(new MineBean(string, 20, R.drawable.personal_icon_notice, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.my_customer);
        C7234l.m30616d(string2, "context.getString(R.string.my_customer)");
        arrayList.add(new MineBean(string2, 10, R.drawable.personal_icon_help, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }

    /* renamed from: a */
    public final void mo20866a(MineBean mineBean, Fragment fragment) {
        Context context;
        int i;
        C7234l.m30617e(fragment, "fragment");
        String str = null;
        Integer valueOf = mineBean == null ? null : Integer.valueOf(mineBean.getType());
        if (valueOf == null || valueOf.intValue() != 16) {
            if (valueOf != null && valueOf.intValue() == 17) {
                C5352i.m23814P(fragment.getContext());
                return;
            } else if (valueOf != null && valueOf.intValue() == 19) {
                C5352i.m23803E(fragment.getContext());
                return;
            } else if (valueOf == null || valueOf.intValue() != 15) {
                if (valueOf != null && valueOf.intValue() == 20) {
                    C5352i.m23830h(fragment, NoticeActivity.class);
                    return;
                } else if (valueOf != null && valueOf.intValue() == 21) {
                    C5352i.m23838p(fragment.getContext());
                    return;
                } else if (valueOf != null && valueOf.intValue() == 2) {
                    C5352i.m23820V(fragment.getContext());
                    return;
                } else {
                    if (valueOf != null && valueOf.intValue() == 5) {
                        context = fragment.getContext();
                        i = 0;
                    } else if (valueOf == null || valueOf.intValue() != 7) {
                        if (valueOf != null && valueOf.intValue() == 13) {
                            C5352i.m23804F(fragment.getContext());
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 6) {
                            C5352i.m23836n(fragment.getContext());
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 10) {
                            if (C5354k.m23866f() == null) {
                                return;
                            }
                            Context context2 = fragment.getContext();
                            ConfigEntity m23866f = C5354k.m23866f();
                            if (m23866f != null) {
                                str = m23866f.getPayqq();
                            }
                            C5352i.m23840r(context2, str);
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 11) {
                            Intent intent = new Intent(fragment.getContext(), SettingsActivity.class);
                            FragmentActivity activity = fragment.getActivity();
                            if (activity == null) {
                                return;
                            }
                            activity.startActivity(intent);
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 22) {
                            C5352i.m23800B(fragment.getContext());
                            return;
                        } else if (valueOf == null || valueOf.intValue() != 23) {
                            return;
                        } else {
                            C5352i.m23829g(fragment.getContext());
                            return;
                        }
                    } else {
                        context = fragment.getContext();
                        i = 1;
                    }
                    C5352i.m23802D(context, i);
                    return;
                }
            }
        }
        C5352i.m23799A(fragment.getContext());
    }

    /* renamed from: b */
    public final ArrayList<MineBean> mo20867b(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        return ApplicationC5319b.f20658h.mo12206i() ? m23961f(context) : m23960e(context);
    }

    /* renamed from: c */
    public final ArrayList<MineBean> mo20868c(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_person_info);
        C7234l.m30616d(string, "context.getString(R.string.my_person_info)");
        arrayList.add(new MineBean(string, 2, R.drawable.icon_my_profile, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.cache_video);
        C7234l.m30616d(string2, "context.getString(R.string.cache_video)");
        arrayList.add(new MineBean(string2, 21, R.drawable.grzx_lxsp, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string3 = context.getString(R.string.add_share_hint);
        C7234l.m30616d(string3, "context.getString(R.string.add_share_hint)");
        arrayList.add(new MineBean(string3, 19, R.drawable.personal_icon_share, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string4 = context.getString(R.string.account_proof);
        C7234l.m30616d(string4, "context.getString(R.string.account_proof)");
        arrayList.add(new MineBean(string4, 23, R.drawable.grzx_zhpz, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string5 = context.getString(R.string.my_footprint);
        C7234l.m30616d(string5, "context.getString(R.string.my_footprint)");
        arrayList.add(new MineBean(string5, 22, R.drawable.personal_icon_my_footprint, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string6 = context.getString(R.string.sys_setting);
        C7234l.m30616d(string6, "context.getString(R.string.sys_setting)");
        arrayList.add(new MineBean(string6, 11, R.drawable.icon_sys_setting, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }

    /* renamed from: d */
    public final ArrayList<MineBean> mo20869d(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_follow);
        C7234l.m30616d(string, "context.getString(R.string.my_follow)");
        arrayList.add(new MineBean(string, 17, R.drawable.mine_my_footprint_1, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.my_buy_video);
        C7234l.m30616d(string2, "context.getString(R.string.my_buy_video)");
        arrayList.add(new MineBean(string2, 16, R.drawable.mine_my_footprint_2, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string3 = context.getString(R.string.like_video_short);
        C7234l.m30616d(string3, "context.getString(R.string.like_video_short)");
        arrayList.add(new MineBean(string3, 5, R.drawable.mine_my_footprint_3, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string4 = context.getString(R.string.like_video_long);
        C7234l.m30616d(string4, "context.getString(R.string.like_video_long)");
        arrayList.add(new MineBean(string4, 7, R.drawable.mine_my_footprint_4, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string5 = context.getString(R.string.my_collect);
        C7234l.m30616d(string5, "context.getString(R.string.my_collect)");
        arrayList.add(new MineBean(string5, 13, R.drawable.mine_my_footprint_5, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string6 = context.getString(R.string.my_download);
        C7234l.m30616d(string6, "context.getString(R.string.my_download)");
        arrayList.add(new MineBean(string6, 21, R.drawable.mine_my_footprint_6, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string7 = context.getString(R.string.my_brose_history);
        C7234l.m30616d(string7, "context.getString(R.string.my_brose_history)");
        arrayList.add(new MineBean(string7, 6, R.drawable.mine_my_footprint_7, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }
}
