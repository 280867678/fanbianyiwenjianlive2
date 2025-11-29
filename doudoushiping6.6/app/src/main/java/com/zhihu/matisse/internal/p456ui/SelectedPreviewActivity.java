package com.zhihu.matisse.internal.p456ui;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import com.zhihu.matisse.internal.entity.Item;
import java.util.ArrayList;

/* renamed from: com.zhihu.matisse.internal.ui.SelectedPreviewActivity */
/* loaded from: classes5.dex */
public class SelectedPreviewActivity extends BasePreviewActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.zhihu.matisse.internal.p456ui.BasePreviewActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        ArrayList parcelableArrayList = getIntent().getBundleExtra("extra_default_bundle").getParcelableArrayList("state_selection");
        this.f55329i.m18348a(parcelableArrayList);
        this.f55329i.notifyDataSetChanged();
        if (this.f55327g.f55258f) {
            this.f55330j.setCheckedNum(1);
        } else {
            this.f55330j.setChecked(true);
        }
        this.f55334n = 0;
        m18371a((Item) parcelableArrayList.get(0));
    }
}
