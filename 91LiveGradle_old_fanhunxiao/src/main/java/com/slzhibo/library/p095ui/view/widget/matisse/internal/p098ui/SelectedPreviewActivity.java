package com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.gen.p060mh.webapp_extensions.matisse.internal.model.SelectedItemCollection;
import com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.BasePreviewActivity;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.SelectionSpec;
import java.util.ArrayList;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.SelectedPreviewActivity */
public class SelectedPreviewActivity extends BasePreviewActivity {
    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.BasePreviewActivity, android.support.p002v4.app.ComponentActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!SelectionSpec.getInstance().hasInited) {
            setResult(0);
            finish();
            return;
        }
        ArrayList parcelableArrayList = getIntent().getBundleExtra(BasePreviewActivity.EXTRA_DEFAULT_BUNDLE).getParcelableArrayList(SelectedItemCollection.STATE_SELECTION);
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
