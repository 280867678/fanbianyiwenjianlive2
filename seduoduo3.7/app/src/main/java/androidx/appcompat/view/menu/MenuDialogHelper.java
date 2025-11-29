package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuPresenter;
import com.lody.virtual.remote.VParceledListSlice;
import com.p380ut.device.AidConstants;

/* loaded from: classes.dex */
public class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {

    /* renamed from: a */
    public MenuBuilder f707a;

    /* renamed from: b */
    public AlertDialog f708b;

    /* renamed from: c */
    public ListMenuPresenter f709c;

    /* renamed from: d */
    public MenuPresenter.Callback f710d;

    public MenuDialogHelper(MenuBuilder menuBuilder) {
        this.f707a = menuBuilder;
    }

    /* renamed from: a */
    public void m42259a(IBinder iBinder) {
        MenuBuilder menuBuilder = this.f707a;
        AlertDialog.Builder builder = new AlertDialog.Builder(menuBuilder.m42276e());
        this.f709c = new ListMenuPresenter(builder.getContext(), C0072R.C0078layout.abc_list_menu_item_layout);
        this.f709c.mo42210a(this);
        this.f707a.m42296a(this.f709c);
        builder.mo20870a(this.f709c.m42314c(), this);
        View i = menuBuilder.m42267i();
        if (i != null) {
            builder.mo20872a(i);
        } else {
            builder.mo20873a(menuBuilder.m42269g()).setTitle(menuBuilder.m42268h());
        }
        builder.mo20874a(this);
        this.f708b = builder.create();
        this.f708b.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f708b.getWindow().getAttributes();
        attributes.type = AidConstants.EVENT_NETWORK_ERROR;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= VParceledListSlice.MAX_FIRST_IPC_SIZE;
        this.f708b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f707a.m42299a((MenuItemImpl) this.f709c.m42314c().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f709c.mo20434a(this.f707a, true);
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
                Window window2 = this.f708b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f708b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f707a.m42290a(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f707a.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: a */
    public void m42260a() {
        AlertDialog alertDialog = this.f708b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* renamed from: a */
    public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
        if (z || menuBuilder == this.f707a) {
            m42260a();
        }
        MenuPresenter.Callback callback = this.f710d;
        if (callback != null) {
            callback.mo42119a(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* renamed from: a */
    public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
        MenuPresenter.Callback callback = this.f710d;
        if (callback != null) {
            return callback.mo42120a(menuBuilder);
        }
        return false;
    }
}
