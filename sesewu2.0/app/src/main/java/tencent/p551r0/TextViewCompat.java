package tencent.p551r0;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.Method;

/* renamed from: tencent.r0.e */
/* loaded from: classes.dex */
public class TextViewCompat implements ActionMode.Callback {

    /* renamed from: a */
    public final ActionMode.Callback f18477a;

    /* renamed from: b */
    public final TextView f18478b;

    /* renamed from: c */
    public Class<?> f18479c;

    /* renamed from: d */
    public Method f18480d;

    /* renamed from: e */
    public boolean f18481e;

    /* renamed from: f */
    public boolean f18482f = false;

    public TextViewCompat(ActionMode.Callback callback, TextView textView) {
        this.f18477a = callback;
        this.f18478b = textView;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f18477a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f18477a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.f18477a.onDestroyActionMode(actionMode);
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p551r0.TextViewCompat.onPrepareActionMode(android.view.ActionMode, android.view.Menu):boolean");
    }
}
