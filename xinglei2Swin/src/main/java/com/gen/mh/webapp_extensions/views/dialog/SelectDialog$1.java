package com.gen.mh.webapp_extensions.views.dialog;

class SelectDialog$1 implements SheetCallBack {
    final /* synthetic */ SelectDialog this$0;

    public void onCancel() {
    }

    SelectDialog$1(SelectDialog selectDialog) {
        this.this$0 = selectDialog;
    }

    public void onSelect(int i, String str) {
        if (SelectDialog.access$000(this.this$0) != null) {
            SelectDialog.access$000(this.this$0).onSelect(i, str);
        }
        this.this$0.dismiss();
    }
}
