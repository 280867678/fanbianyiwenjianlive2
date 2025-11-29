package me.listenzz.navigation;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import me.listenzz.navigation.DialogFrameLayout;

public class DialogLayoutInflater extends LayoutInflater {
    public static final String TAG = "Navigation";
    private LayoutInflater layoutInflater;
    private DialogFrameLayout.OnTouchOutsideListener listener;

    public DialogLayoutInflater(Context context, LayoutInflater layoutInflater2, DialogFrameLayout.OnTouchOutsideListener onTouchOutsideListener) {
        super(context);
        this.layoutInflater = layoutInflater2;
        this.listener = onTouchOutsideListener;
    }

    public LayoutInflater cloneInContext(Context context) {
        return this.layoutInflater.cloneInContext(context);
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i, @Nullable ViewGroup viewGroup, boolean z) {
        DialogFrameLayout dialogFrameLayout = new DialogFrameLayout(getContext());
        dialogFrameLayout.setOnTouchOutsideListener(this.listener);
        dialogFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.layoutInflater.inflate(i, (ViewGroup) dialogFrameLayout, true);
        return dialogFrameLayout;
    }
}
