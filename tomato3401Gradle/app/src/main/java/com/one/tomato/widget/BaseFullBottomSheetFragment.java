package com.one.tomato.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.support.design.widget.BottomSheetBehavior;
import android.support.design.widget.BottomSheetDialog;
import android.support.design.widget.BottomSheetDialogFragment;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.broccoli.bh.R;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseFullBottomSheetFragment.kt */
/* loaded from: classes3.dex */
public class BaseFullBottomSheetFragment extends BottomSheetDialogFragment {
    private HashMap _$_findViewCache;
    private BottomSheetBehavior<FrameLayout> behavior;
    private int topOffset;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.support.design.widget.BottomSheetDialogFragment, android.support.v7.app.AppCompatDialogFragment, android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            return new BottomSheetDialog(context, R.style.fq_BottomDialog);
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setSoftInputMode(2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialog2).getDelegate().findViewById(R.id.design_bottom_sheet);
            if (frameLayout != null) {
                frameLayout.getLayoutParams().height = getFrameLayoutHeight();
                this.behavior = BottomSheetBehavior.from(frameLayout);
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setState(3);
                    return;
                }
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.support.design.widget.BottomSheetDialog");
    }

    private final int getFrameLayoutHeight() {
        if (getContext() == null) {
            return 1920;
        }
        Context context = getContext();
        if (context != null) {
            Object systemService = context.getSystemService("window");
            if (systemService != null) {
                Point point = new Point();
                ((WindowManager) systemService).getDefaultDisplay().getSize(point);
                return point.y - getTopOffset();
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final int getTopOffset() {
        return this.topOffset;
    }

    public final void setTopOffset(int i) {
        this.topOffset = i;
    }
}
