package com.google.android.material.button;

import androidx.annotation.NonNull;

class MaterialButtonToggleGroup$CheckedStateTracker implements MaterialButton$OnCheckedChangeListener {
    final /* synthetic */ MaterialButtonToggleGroup this$0;

    private MaterialButtonToggleGroup$CheckedStateTracker(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.this$0 = materialButtonToggleGroup;
    }

    public void onCheckedChanged(@NonNull MaterialButton materialButton, boolean z) {
        if (!MaterialButtonToggleGroup.access$300(this.this$0)) {
            if (MaterialButtonToggleGroup.access$400(this.this$0)) {
                MaterialButtonToggleGroup.access$502(this.this$0, z ? materialButton.getId() : -1);
            }
            MaterialButtonToggleGroup.access$600(this.this$0, materialButton.getId(), z);
            MaterialButtonToggleGroup.access$700(this.this$0, materialButton.getId(), z);
            this.this$0.invalidate();
        }
    }
}
