package a.b.h.i;

import a.b.c.i;
import a.b.h.i.e;
import a.b.h.i.m;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: b  reason: collision with root package name */
    public g f250b;

    /* renamed from: c  reason: collision with root package name */
    public i f251c;

    /* renamed from: d  reason: collision with root package name */
    public e f252d;

    public h(g gVar) {
        this.f250b = gVar;
    }

    @Override // a.b.h.i.m.a
    public void a(g gVar, boolean z) {
        i iVar;
        if ((z || gVar == this.f250b) && (iVar = this.f251c) != null) {
            iVar.dismiss();
        }
    }

    @Override // a.b.h.i.m.a
    public boolean b(g gVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f250b.r(((e.a) this.f252d.b()).getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.f252d;
        g gVar = this.f250b;
        m.a aVar = eVar.f233f;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f251c.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f251c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f250b.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f250b.performShortcut(i, keyEvent, 0);
    }
}
