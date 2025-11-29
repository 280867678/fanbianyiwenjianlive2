package android.support.p036v7.view.menu;

import android.content.Context;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.view.ActionProvider;
import android.support.p036v7.view.menu.MenuItemWrapperICS;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.view.menu.l */
/* loaded from: classes.dex */
public class MenuItemWrapperJB extends MenuItemWrapperICS {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuItemWrapperJB(Context context, SupportMenuItem bVar) {
        super(context, bVar);
    }

    @Override // android.support.p036v7.view.menu.MenuItemWrapperICS
    /* renamed from: a */
    MenuItemWrapperICS.C0608a mo22932a(ActionProvider actionProvider) {
        return new ActionProvider$VisibilityListenerC0612a(this.f3172a, actionProvider);
    }

    /* compiled from: MenuItemWrapperJB.java */
    /* renamed from: android.support.v7.view.menu.l$a */
    /* loaded from: classes.dex */
    class ActionProvider$VisibilityListenerC0612a extends MenuItemWrapperICS.C0608a implements ActionProvider.VisibilityListener {

        /* renamed from: c */
        ActionProvider.AbstractC0484b f3299c;

        public ActionProvider$VisibilityListenerC0612a(Context context, android.view.ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // android.support.p025v4.view.ActionProvider
        /* renamed from: a */
        public View mo22930a(MenuItem menuItem) {
            return this.f3294a.onCreateActionView(menuItem);
        }

        @Override // android.support.p025v4.view.ActionProvider
        /* renamed from: b */
        public boolean mo22929b() {
            return this.f3294a.overridesItemVisibility();
        }

        @Override // android.support.p025v4.view.ActionProvider
        /* renamed from: c */
        public boolean mo22928c() {
            return this.f3294a.isVisible();
        }

        @Override // android.support.p025v4.view.ActionProvider
        /* renamed from: a */
        public void mo22931a(ActionProvider.AbstractC0484b bVar) {
            this.f3299c = bVar;
            this.f3294a.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ActionProvider.AbstractC0484b bVar = this.f3299c;
            if (bVar != null) {
                bVar.mo22939a(z);
            }
        }
    }
}
