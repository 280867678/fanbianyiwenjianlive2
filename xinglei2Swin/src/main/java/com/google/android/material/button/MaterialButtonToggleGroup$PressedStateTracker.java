package com.google.android.material.button;

import androidx.annotation.NonNull;

class MaterialButtonToggleGroup$PressedStateTracker implements MaterialButton$OnPressedChangeListener {
    final /* synthetic */ MaterialButtonToggleGroup this$0;

    private MaterialButtonToggleGroup$PressedStateTracker(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.this$0 = materialButtonToggleGroup;
    }

    public void onPressedChanged(@NonNull MaterialButton materialButton, boolean z) {
        MaterialButtonToggleGroup.access$700(this.this$0, materialButton.getId(), materialButton.isChecked());
        this.this$0.invalidate();
    }
}
