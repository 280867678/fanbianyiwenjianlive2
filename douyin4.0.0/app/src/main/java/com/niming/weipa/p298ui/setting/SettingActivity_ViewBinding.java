package com.niming.weipa.p298ui.setting;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.setting.SettingActivity_ViewBinding */
/* loaded from: classes2.dex */
public class SettingActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SettingActivity f32165b;

    /* renamed from: c */
    private View f32166c;

    /* renamed from: d */
    private View f32167d;

    /* renamed from: e */
    private View f32168e;

    /* renamed from: f */
    private View f32169f;

    /* renamed from: g */
    private View f32170g;

    /* renamed from: h */
    private View f32171h;

    /* renamed from: i */
    private View f32172i;

    @UiThread
    public SettingActivity_ViewBinding(SettingActivity settingActivity) {
        this(settingActivity, settingActivity.getWindow().getDecorView());
    }

    @UiThread
    public SettingActivity_ViewBinding(final SettingActivity settingActivity, View view) {
        this.f32165b = settingActivity;
        settingActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        View a = Utils.m34304a(view, (int) R.id.item_bind_phone, "field 'itemBindPhone' and method 'onViewClicked'");
        settingActivity.itemBindPhone = (ItemView) Utils.m34298c(a, R.id.item_bind_phone, "field 'itemBindPhone'", ItemView.class);
        this.f32166c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        settingActivity.itemLock = (ItemView) Utils.m34300b(view, R.id.item_lock, "field 'itemLock'", ItemView.class);
        View a2 = Utils.m34304a(view, (int) R.id.item_online_feedback, "field 'itemOnlineFeedback' and method 'onViewClicked'");
        settingActivity.itemOnlineFeedback = (ItemView) Utils.m34298c(a2, R.id.item_online_feedback, "field 'itemOnlineFeedback'", ItemView.class);
        this.f32167d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a3 = Utils.m34304a(view, (int) R.id.item_clean_cache, "field 'itemCleanCache' and method 'onViewClicked'");
        settingActivity.itemCleanCache = (ItemView) Utils.m34298c(a3, R.id.item_clean_cache, "field 'itemCleanCache'", ItemView.class);
        this.f32168e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a4 = Utils.m34304a(view, (int) R.id.item_check_update, "field 'itemCheckUpdate' and method 'onViewClicked'");
        settingActivity.itemCheckUpdate = (ItemView) Utils.m34298c(a4, R.id.item_check_update, "field 'itemCheckUpdate'", ItemView.class);
        this.f32169f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a5 = Utils.m34304a(view, (int) R.id.tvSwitch, "field 'tvSwitch' and method 'onViewClicked'");
        settingActivity.tvSwitch = (TextView) Utils.m34298c(a5, R.id.tvSwitch, "field 'tvSwitch'", TextView.class);
        this.f32170g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        settingActivity.itemBindInviteCode = (ItemView) Utils.m34300b(view, R.id.item_bind_invite_code, "field 'itemBindInviteCode'", ItemView.class);
        View a6 = Utils.m34304a(view, (int) R.id.item_find_account, "method 'onViewClicked'");
        this.f32171h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                settingActivity.onViewClicked(view2);
            }
        });
        View a7 = Utils.m34304a(view, (int) R.id.item_id_card, "method 'onViewClicked'");
        this.f32172i = a7;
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
        SettingActivity settingActivity = this.f32165b;
        if (settingActivity != null) {
            this.f32165b = null;
            settingActivity.titleView = null;
            settingActivity.itemBindPhone = null;
            settingActivity.itemLock = null;
            settingActivity.itemOnlineFeedback = null;
            settingActivity.itemCleanCache = null;
            settingActivity.itemCheckUpdate = null;
            settingActivity.tvSwitch = null;
            settingActivity.itemBindInviteCode = null;
            this.f32166c.setOnClickListener(null);
            this.f32166c = null;
            this.f32167d.setOnClickListener(null);
            this.f32167d = null;
            this.f32168e.setOnClickListener(null);
            this.f32168e = null;
            this.f32169f.setOnClickListener(null);
            this.f32169f = null;
            this.f32170g.setOnClickListener(null);
            this.f32170g = null;
            this.f32171h.setOnClickListener(null);
            this.f32171h = null;
            this.f32172i.setOnClickListener(null);
            this.f32172i = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
