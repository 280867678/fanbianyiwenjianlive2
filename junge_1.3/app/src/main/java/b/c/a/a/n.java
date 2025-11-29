package b.c.a.a;

import android.widget.CompoundButton;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class n implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2580a;

    public n(AppSettingActivity appSettingActivity) {
        this.f2580a = appSettingActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        AppSettingActivity appSettingActivity = this.f2580a;
        f.d(appSettingActivity.z, "fileSwitch", appSettingActivity.y.isChecked());
    }
}
