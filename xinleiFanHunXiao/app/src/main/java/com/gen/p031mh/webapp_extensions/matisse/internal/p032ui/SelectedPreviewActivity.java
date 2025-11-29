package com.gen.p031mh.webapp_extensions.matisse.internal.p032ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import java.util.ArrayList;

/* renamed from: com.gen.mh.webapp_extensions.matisse.internal.ui.SelectedPreviewActivity */
/* loaded from: classes7.dex */
public class SelectedPreviewActivity extends BasePreviewActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p031mh.webapp_extensions.matisse.internal.p032ui.BasePreviewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.getInstance().hasInited) {
            setResult(0);
            finish();
            return;
        }
        ArrayList parcelableArrayList = getIntent().getBundleExtra("extra_default_bundle").getParcelableArrayList("state_selection");
        this.mAdapter.addAll(parcelableArrayList);
        this.mAdapter.notifyDataSetChanged();
        if (this.mSpec.countable) {
            this.mCheckView.setCheckedNum(1);
        } else {
            this.mCheckView.setChecked(true);
        }
        this.mPreviousPos = 0;
        updateSize((Item) parcelableArrayList.get(0));
    }
}
