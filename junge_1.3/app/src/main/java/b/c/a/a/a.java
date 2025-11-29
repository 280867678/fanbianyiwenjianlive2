package b.c.a.a;

import android.widget.CompoundButton;
import com.junge.algorithmAide.Activity.AddDynamicClass;

/* loaded from: classes.dex */
public class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddDynamicClass f2565a;

    public a(AddDynamicClass addDynamicClass) {
        this.f2565a = addDynamicClass;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f2565a.s.setChecked(false);
        }
    }
}
