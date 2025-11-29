package b.c.a.a;

import android.widget.CompoundButton;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class j implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2576a;

    public j(AppSettingActivity appSettingActivity) {
        this.f2576a = appSettingActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        AppSettingActivity appSettingActivity = this.f2576a;
        f.d(appSettingActivity.z, "logSwitch", appSettingActivity.t.isChecked());
    }
}
