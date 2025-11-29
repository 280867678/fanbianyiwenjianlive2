package b.c.a.a;

import android.widget.CompoundButton;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class l implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2578a;

    public l(AppSettingActivity appSettingActivity) {
        this.f2578a = appSettingActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        AppSettingActivity appSettingActivity = this.f2578a;
        f.d(appSettingActivity.z, "exitSwitch", appSettingActivity.v.isChecked());
    }
}
