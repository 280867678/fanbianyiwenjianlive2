package a.p;

import a.p.p;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@p.b("activity")
/* loaded from: classes.dex */
public class a extends p<C0024a> {

    /* renamed from: a  reason: collision with root package name */
    public Context f1169a;

    /* renamed from: b  reason: collision with root package name */
    public Activity f1170b;

    /* renamed from: a.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0024a extends i {
        public Intent i;
        public String j;

        public C0024a(p<? extends C0024a> pVar) {
            super(pVar);
        }

        @Override // a.p.i
        public void d(Context context, AttributeSet attributeSet) {
            super.d(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, r.f1225a);
            String string = obtainAttributes.getString(4);
            if (string != null) {
                string = string.replace("${applicationId}", context.getPackageName());
            }
            if (this.i == null) {
                this.i = new Intent();
            }
            this.i.setPackage(string);
            String string2 = obtainAttributes.getString(0);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                ComponentName componentName = new ComponentName(context, string2);
                if (this.i == null) {
                    this.i = new Intent();
                }
                this.i.setComponent(componentName);
            }
            String string3 = obtainAttributes.getString(1);
            if (this.i == null) {
                this.i = new Intent();
            }
            this.i.setAction(string3);
            String string4 = obtainAttributes.getString(2);
            if (string4 != null) {
                Uri parse = Uri.parse(string4);
                if (this.i == null) {
                    this.i = new Intent();
                }
                this.i.setData(parse);
            }
            this.j = obtainAttributes.getString(3);
            obtainAttributes.recycle();
        }

        @Override // a.p.i
        public boolean e() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements p.a {
    }

    public a(Context context) {
        this.f1169a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.f1170b = (Activity) context;
                return;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }

    @Override // a.p.p
    public C0024a a() {
        return new C0024a(this);
    }

    @Override // a.p.p
    public i b(C0024a aVar, Bundle bundle, n nVar, p.a aVar2) {
        Activity activity;
        Intent intent;
        int intExtra;
        C0024a aVar3 = aVar;
        if (aVar3.i != null) {
            Intent intent2 = new Intent(aVar3.i);
            if (bundle != null) {
                intent2.putExtras(bundle);
                String str = aVar3.j;
                if (!TextUtils.isEmpty(str)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle.containsKey(group)) {
                            matcher.appendReplacement(stringBuffer, "");
                            stringBuffer.append(Uri.encode(bundle.get(group).toString()));
                        } else {
                            throw new IllegalArgumentException("Could not find " + group + " in " + bundle + " to fill data pattern " + str);
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    intent2.setData(Uri.parse(stringBuffer.toString()));
                }
            }
            boolean z = aVar2 instanceof b;
            int i = 0;
            if (z) {
                ((b) aVar2).getClass();
                intent2.addFlags(0);
            }
            if (!(this.f1169a instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            if (nVar != null && nVar.f1209a) {
                intent2.addFlags(536870912);
            }
            Activity activity2 = this.f1170b;
            if (!(activity2 == null || (intent = activity2.getIntent()) == null || (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) == 0)) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
            }
            intent2.putExtra("android-support-navigation:ActivityNavigator:current", aVar3.f1195d);
            if (nVar != null) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", nVar.f1214f);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", nVar.f1215g);
            }
            if (z) {
                ((b) aVar2).getClass();
            }
            this.f1169a.startActivity(intent2);
            if (nVar == null || (activity = this.f1170b) == null) {
                return null;
            }
            int i2 = nVar.f1212d;
            int i3 = nVar.f1213e;
            if (i2 == -1 && i3 == -1) {
                return null;
            }
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 != -1) {
                i = i3;
            }
            activity.overridePendingTransition(i2, i);
            return null;
        }
        StringBuilder i4 = b.a.a.a.a.i("Destination ");
        i4.append(aVar3.f1195d);
        i4.append(" does not have an Intent set.");
        throw new IllegalStateException(i4.toString());
    }

    @Override // a.p.p
    public boolean e() {
        Activity activity = this.f1170b;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
