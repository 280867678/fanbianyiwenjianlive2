package b.c.a.a;

import android.widget.CompoundButton;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class i implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2575a;

    public i(AppSettingActivity appSettingActivity) {
        this.f2575a = appSettingActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        AppSettingActivity appSettingActivity = this.f2575a;
        f.d(appSettingActivity.z, "cipherSwitch", appSettingActivity.s.isChecked());
    }
}
