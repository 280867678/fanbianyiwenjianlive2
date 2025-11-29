package b.c.a.a;

import android.widget.CompoundButton;
import android.widget.Toast;
import com.junge.algorithmAide.Activity.AddDynamicClass;

/* loaded from: classes.dex */
public class b implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddDynamicClass f2566a;

    public b(AddDynamicClass addDynamicClass) {
        this.f2566a = addDynamicClass;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.f2566a.r.isChecked() && z) {
            Toast.makeText(this.f2566a, "构造函数不支持拦截", 0).show();
            this.f2566a.s.setChecked(false);
        }
    }
}
