package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Item;
import java.util.ArrayList;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.SelectionSpec;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.SelectedPreviewActivity */
/* loaded from: classes2.dex */
public class SelectedPreviewActivity extends BasePreviewActivity {
    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.BasePreviewActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.m2024g().f19722q) {
            setResult(0);
            finish();
            return;
        }
        ArrayList parcelableArrayList = getIntent().getBundleExtra("extra_default_bundle").getParcelableArrayList("state_selection");
        this.f8906e.m13743a(parcelableArrayList);
        this.f8906e.notifyDataSetChanged();
        if (this.f8904c.f19711f) {
            this.f8907f.setCheckedNum(1);
        } else {
            this.f8907f.setChecked(true);
        }
        this.f8911j = 0;
        m13765b((Item) parcelableArrayList.get(0));
    }
}
