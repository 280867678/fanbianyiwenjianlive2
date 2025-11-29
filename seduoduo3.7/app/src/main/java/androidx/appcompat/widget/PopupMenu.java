package androidx.appcompat.widget;

import android.view.MenuItem;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.ShowableListMenu;

/* loaded from: classes.dex */
public class PopupMenu {

    /* renamed from: a */
    public final MenuPopupHelper f1162a;

    /* renamed from: b */
    public OnMenuItemClickListener f1163b;

    /* renamed from: c */
    public OnDismissListener f1164c;

    /* renamed from: androidx.appcompat.widget.PopupMenu$1 */
    /* loaded from: classes.dex */
    public class C01511 implements MenuBuilder.Callback {
        public final /* synthetic */ PopupMenu this$0;

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public void mo20410a(@NonNull MenuBuilder menuBuilder) {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
            OnMenuItemClickListener onMenuItemClickListener = this.this$0.f1163b;
            if (onMenuItemClickListener != null) {
                return onMenuItemClickListener.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.PopupMenu$2 */
    /* loaded from: classes.dex */
    public class C01522 implements PopupWindow.OnDismissListener {
        public final /* synthetic */ PopupMenu this$0;

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            PopupMenu popupMenu = this.this$0;
            OnDismissListener onDismissListener = popupMenu.f1164c;
            if (onDismissListener != null) {
                onDismissListener.m41829a(popupMenu);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.PopupMenu$3 */
    /* loaded from: classes.dex */
    public class C01533 extends ForwardingListener {
        public final /* synthetic */ PopupMenu this$0;

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: b */
        public ShowableListMenu mo41832b() {
            return this.this$0.f1162a.m42218c();
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: c */
        public boolean mo41831c() {
            this.this$0.m41833b();
            return true;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: d */
        public boolean mo41830d() {
            this.this$0.m41834a();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface OnDismissListener {
        /* renamed from: a */
        void m41829a(PopupMenu popupMenu);
    }

    /* loaded from: classes.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* renamed from: a */
    public void m41834a() {
        this.f1162a.m42219b();
    }

    /* renamed from: b */
    public void m41833b() {
        this.f1162a.m42216f();
    }
}
