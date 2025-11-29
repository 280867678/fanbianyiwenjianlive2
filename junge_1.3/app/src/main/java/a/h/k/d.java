package a.h.k;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class d implements ActionMode.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final ActionMode.Callback f964a;

    /* renamed from: b  reason: collision with root package name */
    public final TextView f965b;

    /* renamed from: c  reason: collision with root package name */
    public Class<?> f966c;

    /* renamed from: d  reason: collision with root package name */
    public Method f967d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f968e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f969f = false;

    public d(ActionMode.Callback callback, TextView textView) {
        this.f964a = callback;
        this.f965b = textView;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f964a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f964a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.f964a.onDestroyActionMode(actionMode);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x009f A[SYNTHETIC] */
    @Override // android.view.ActionMode.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPrepareActionMode(android.view.ActionMode r13, android.view.Menu r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.k.d.onPrepareActionMode(android.view.ActionMode, android.view.Menu):boolean");
    }
}
