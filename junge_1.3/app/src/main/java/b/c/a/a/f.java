package b.c.a.a;

import android.widget.CompoundButton;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class f implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2572a;

    public f(AppSettingActivity appSettingActivity) {
        this.f2572a = appSettingActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        AppSettingActivity appSettingActivity = this.f2572a;
        b.c.a.g.f.d("config", appSettingActivity.z, appSettingActivity.q.isChecked());
    }
}
