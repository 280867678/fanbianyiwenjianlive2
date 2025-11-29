package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

public class SelectedPreviewActivity extends BasePreviewActivity {
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (SelectionSpec.getInstance().hasInited == null) {
            setResult(0);
            finish();
            return;
        }
        bundle = getIntent().getBundleExtra("extra_default_bundle").getParcelableArrayList("state_selection");
        this.mAdapter.addAll(bundle);
        this.mAdapter.notifyDataSetChanged();
        if (this.mSpec.countable) {
            this.mCheckView.setCheckedNum(1);
        } else {
            this.mCheckView.setChecked(true);
        }
        this.mPreviousPos = 0;
        updateSize((Item) bundle.get(0));
    }
}
