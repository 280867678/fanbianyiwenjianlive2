package sakura.bottommenulibrary.bottompopfragmentmenu;

/* renamed from: sakura.bottommenulibrary.bottompopfragmentmenu.a */
/* loaded from: classes2.dex */
public class MenuItem {

    /* renamed from: a */
    private String f26472a;

    /* renamed from: b */
    private EnumC7444a f26473b;

    /* compiled from: MenuItem.java */
    /* renamed from: sakura.bottommenulibrary.bottompopfragmentmenu.a$a */
    /* loaded from: classes2.dex */
    public enum EnumC7444a {
        COMMON,
        STRESS
    }

    public MenuItem() {
        this.f26473b = EnumC7444a.COMMON;
    }

    public MenuItem(String str, EnumC7444a aVar) {
        this.f26473b = EnumC7444a.COMMON;
        this.f26472a = str;
        this.f26473b = aVar;
    }

    public MenuItem(String str) {
        this.f26473b = EnumC7444a.COMMON;
        this.f26472a = str;
    }

    /* renamed from: a */
    public String m37a() {
        return this.f26472a;
    }

    /* renamed from: b */
    public EnumC7444a m36b() {
        return this.f26473b;
    }
}
