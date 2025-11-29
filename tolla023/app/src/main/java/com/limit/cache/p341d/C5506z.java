package com.limit.cache.p341d;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.just.agentweb.DefaultWebClient;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.MineBean;
import com.limit.cache.p348ui.page.mine.NoticeActivity;
import com.limit.cache.p348ui.page.mine.SettingsActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6889d;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.z */
/* loaded from: classes.dex */
public final class C5506z {

    /* renamed from: a */
    public static final C5506z f23208a = new C5506z();

    private C5506z() {
    }

    /* renamed from: a */
    public final void m8168a(MineBean mineBean, Fragment fragment) {
        Context context;
        int i;
        C7603l.m1980e(fragment, "fragment");
        String str = null;
        Integer valueOf = mineBean == null ? null : Integer.valueOf(mineBean.getType());
        if (valueOf != null && valueOf.intValue() == 14) {
            C5477j.m8331L(fragment.getContext());
            return;
        }
        if (valueOf == null || valueOf.intValue() != 16) {
            if (valueOf != null && valueOf.intValue() == 17) {
                C5477j.m8320W(fragment.getContext());
                return;
            } else if (valueOf != null && valueOf.intValue() == 19) {
                C5477j.m8333J(fragment.getContext());
                return;
            } else if (valueOf == null || valueOf.intValue() != 15) {
                if (valueOf != null && valueOf.intValue() == 20) {
                    C5477j.m8301l(fragment, NoticeActivity.class);
                    return;
                } else if (valueOf != null && valueOf.intValue() == 21) {
                    C5477j.m8293t(fragment.getContext());
                    return;
                } else if (valueOf != null && valueOf.intValue() == 2) {
                    C5477j.m8313b0(fragment.getContext());
                    return;
                } else {
                    if (valueOf != null && valueOf.intValue() == 5) {
                        context = fragment.getContext();
                        i = 0;
                    } else if (valueOf == null || valueOf.intValue() != 7) {
                        if (valueOf != null && valueOf.intValue() == 13) {
                            C5477j.m8332K(fragment.getContext());
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 6) {
                            C5477j.m8295r(fragment.getContext());
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 10) {
                            if (C5479l.m8256f() == null) {
                                return;
                            }
                            Context context2 = fragment.getContext();
                            ConfigEntity m8256f = C5479l.m8256f();
                            if (m8256f != null) {
                                str = m8256f.getPayqq();
                            }
                            C5477j.m8291v(context2, str);
                            return;
                        } else if (valueOf != null && valueOf.intValue() == 12) {
                            C5477j.m8290w(fragment.getContext());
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
                            C5477j.m8336G(fragment.getContext());
                            return;
                        } else if (valueOf == null || valueOf.intValue() != 23) {
                            return;
                        } else {
                            C5477j.m8302k(fragment.getContext());
                            return;
                        }
                    } else {
                        context = fragment.getContext();
                        i = 1;
                    }
                    C5477j.m8334I(context, i);
                    return;
                }
            }
        }
        C5477j.m8337F(fragment.getContext());
    }

    /* renamed from: b */
    public final ArrayList<MineBean> m8167b(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_customer);
        C7603l.m1981d(string, "context.getString(R.string.my_customer)");
        arrayList.add(new MineBean(string, 10, R.drawable.wo_kefu, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.add_share_hint);
        C7603l.m1981d(string2, "context.getString(R.string.add_share_hint)");
        arrayList.add(new MineBean(string2, 19, R.drawable.personal_icon_share, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string3 = context.getString(R.string.account_proof);
        C7603l.m1981d(string3, "context.getString(R.string.account_proof)");
        arrayList.add(new MineBean(string3, 23, R.drawable.grzx_zhpz, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string4 = context.getString(R.string.my_footprint);
        C7603l.m1981d(string4, "context.getString(R.string.my_footprint)");
        arrayList.add(new MineBean(string4, 22, R.drawable.personal_icon_my_footprint, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string5 = context.getString(R.string.sys_setting);
        C7603l.m1981d(string5, "context.getString(R.string.sys_setting)");
        arrayList.add(new MineBean(string5, 11, R.drawable.icon_sys_setting, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }

    /* renamed from: c */
    public final ArrayList<MineBean> m8166c(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        ArrayList<MineBean> arrayList = new ArrayList<>();
        String string = context.getString(R.string.my_buy_video);
        C7603l.m1981d(string, "context.getString(R.string.my_buy_video)");
        arrayList.add(new MineBean(string, 16, R.mipmap.mine_my_footprint_2, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string2 = context.getString(R.string.like_video_long);
        C7603l.m1981d(string2, "context.getString(R.string.like_video_long)");
        arrayList.add(new MineBean(string2, 7, R.mipmap.mine_my_footprint_4, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string3 = context.getString(R.string.my_collect);
        C7603l.m1981d(string3, "context.getString(R.string.my_collect)");
        arrayList.add(new MineBean(string3, 13, R.mipmap.mine_my_footprint_5, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        String string4 = context.getString(R.string.my_brose_history);
        C7603l.m1981d(string4, "context.getString(R.string.my_brose_history)");
        arrayList.add(new MineBean(string4, 6, R.mipmap.mine_my_footprint_7, DefaultWebClient.DERECT_OPEN_OTHER_PAGE));
        return arrayList;
    }
}
