package com.one.tomato.dialog;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* compiled from: GamePlayDialog.kt */
final class GamePlayDialog$receiveMessageFromJS$1 implements Runnable {
    final /* synthetic */ String $str;
    final /* synthetic */ GamePlayDialog this$0;

    GamePlayDialog$receiveMessageFromJS$1(GamePlayDialog gamePlayDialog, String str) {
        this.this$0 = gamePlayDialog;
        this.$str = str;
    }

    public final void run() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.$str));
        if (this.this$0.getOwnerActivity() != null) {
            Activity ownerActivity = this.this$0.getOwnerActivity();
            if (ownerActivity != null) {
                ownerActivity.startActivity(intent);
                return;
            }
            return;
        }
        this.this$0.getContext().startActivity(intent);
    }
}
