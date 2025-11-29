package com.google.android.exoplayer2.drm;

class OfflineLicenseHelper$1 implements DefaultDrmSessionEventListener {
    final /* synthetic */ OfflineLicenseHelper this$0;

    OfflineLicenseHelper$1(OfflineLicenseHelper offlineLicenseHelper) {
        this.this$0 = offlineLicenseHelper;
    }

    public void onDrmKeysLoaded() {
        OfflineLicenseHelper.access$000(this.this$0).open();
    }

    public void onDrmSessionManagerError(Exception exception) {
        OfflineLicenseHelper.access$000(this.this$0).open();
    }

    public void onDrmKeysRestored() {
        OfflineLicenseHelper.access$000(this.this$0).open();
    }

    public void onDrmKeysRemoved() {
        OfflineLicenseHelper.access$000(this.this$0).open();
    }
}
