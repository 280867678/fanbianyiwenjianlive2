package com.niming.weipa.p274ui.setting;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.setting.SettingActivity_ViewBinding */
/* loaded from: classes2.dex */
public class SettingActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SettingActivity f28730b;

    /* renamed from: c */
    private View f28731c;

    /* renamed from: d */
    private View f28732d;

    /* renamed from: e */
    private View f28733e;

    /* renamed from: f */
    private View f28734f;

    /* renamed from: g */
    private View f28735g;

    /* renamed from: h */
    private View f28736h;

    /* renamed from: i */
    private View f28737i;

    @UiThread
    public SettingActivity_ViewBinding(SettingActivity settingActivity) {
        this(settingActivity, settingActivity.getWindow().getDecorView());
    }

    @UiThread
    public SettingActivity_ViewBinding(final SettingActivity settingActivity, View view) {
        this.f28730b = settingActivity;
        settingActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        View a = Utils.m30447a(view, (int) R.id.item_bind_phone, "field 'itemBindPhone' and method 'onViewClicked'");
        settingActivity.itemBindPhone = (ItemView) Utils.m30441c(a, R.id.item_bind_phone, "field 'itemBindPhone'", ItemView.class);
        this.f28731c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        settingActivity.itemLock = (ItemView) Utils.m30443b(view, R.id.item_lock, "field 'itemLock'", ItemView.class);
        View a2 = Utils.m30447a(view, (int) R.id.item_online_feedback, "field 'itemOnlineFeedback' and method 'onViewClicked'");
        settingActivity.itemOnlineFeedback = (ItemView) Utils.m30441c(a2, R.id.item_online_feedback, "field 'itemOnlineFeedback'", ItemView.class);
        this.f28732d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a3 = Utils.m30447a(view, (int) R.id.item_clean_cache, "field 'itemCleanCache' and method 'onViewClicked'");
        settingActivity.itemCleanCache = (ItemView) Utils.m30441c(a3, R.id.item_clean_cache, "field 'itemCleanCache'", ItemView.class);
        this.f28733e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a4 = Utils.m30447a(view, (int) R.id.item_check_update, "field 'itemCheckUpdate' and method 'onViewClicked'");
        settingActivity.itemCheckUpdate = (ItemView) Utils.m30441c(a4, R.id.item_check_update, "field 'itemCheckUpdate'", ItemView.class);
        this.f28734f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a5 = Utils.m30447a(view, (int) R.id.tvSwitch, "field 'tvSwitch' and method 'onViewClicked'");
        settingActivity.tvSwitch = (TextView) Utils.m30441c(a5, R.id.tvSwitch, "field 'tvSwitch'", TextView.class);
        this.f28735g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        settingActivity.itemBindInviteCode = (ItemView) Utils.m30443b(view, R.id.item_bind_invite_code, "field 'itemBindInviteCode'", ItemView.class);
        View a6 = Utils.m30447a(view, (int) R.id.item_find_account, "method 'onViewClicked'");
        this.f28736h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a7 = Utils.m30447a(view, (int) R.id.item_id_card, "method 'onViewClicked'");
        this.f28737i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SettingActivity settingActivity = this.f28730b;
        if (settingActivity != null) {
            this.f28730b = null;
            settingActivity.titleView = null;
            settingActivity.itemBindPhone = null;
            settingActivity.itemLock = null;
            settingActivity.itemOnlineFeedback = null;
            settingActivity.itemCleanCache = null;
            settingActivity.itemCheckUpdate = null;
            settingActivity.tvSwitch = null;
            settingActivity.itemBindInviteCode = null;
            this.f28731c.setOnClickListener(null);
            this.f28731c = null;
            this.f28732d.setOnClickListener(null);
            this.f28732d = null;
            this.f28733e.setOnClickListener(null);
            this.f28733e = null;
            this.f28734f.setOnClickListener(null);
            this.f28734f = null;
            this.f28735g.setOnClickListener(null);
            this.f28735g = null;
            this.f28736h.setOnClickListener(null);
            this.f28736h = null;
            this.f28737i.setOnClickListener(null);
            this.f28737i = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
