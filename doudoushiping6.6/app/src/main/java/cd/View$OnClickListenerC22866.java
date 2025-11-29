package cd;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22866 implements View.OnClickListener {

    /* renamed from: ̗̙̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    private Context f69430;

    /* renamed from: ̗̙̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private final View f69431;

    /* renamed from: ̙̗̗̖̗̙  reason: not valid java name and contains not printable characters */
    private final String f69432;

    /* renamed from: ̙̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    private Method f69433;

    public View$OnClickListenerC22866(@AbstractC22905 View view, @AbstractC22905 String str) {
        this.f69431 = view;
        this.f69432 = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@AbstractC22905 View view) {
        if (this.f69433 == null) {
            m68897(this.f69431.getContext(), this.f69432);
        }
        try {
            this.f69433.invoke(this.f69430, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(CryptoBox.decrypt("20E1F00375A66CF33A5A35DFB319F3EAC8D5A6A3EC1EF86B864BDE688F984E016CD72C041D110E5DD5FAE1DAC8FA497AC8953E93E6749B04"), e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException(CryptoBox.decrypt("20E1F00375A66CF33A5A35DFB319F3EA1EC1142B22775A13FFD3574B76C795991203EA4A7B7AEE471AB13979E2B90E9F"), e2);
        }
    }

    @AbstractC22905
    /* renamed from: ̗ */
    private void m68897(@AbstractC22926 Context context, @AbstractC22905 String str) {
        int id;
        String str2;
        Method method;
        while (context != null) {
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(this.f69432, View.class)) != null) {
                    this.f69433 = method;
                    this.f69430 = context;
                    return;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        if (this.f69431.getId() == -1) {
            str2 = "";
        } else {
            str2 = " with id '" + this.f69431.getContext().getResources().getResourceEntryName(id) + "'";
        }
        throw new IllegalStateException(CryptoBox.decrypt("20E1F00375A66CF3AFA08899880F641C6A7F5EBF759011CB") + this.f69432 + CryptoBox.decrypt("270A3C030A37409C95D573178BA2E854FFC9931715F9AD9B872C9FACA224CC4D069438D6507F4BB334DE7B95116C3593A76E9705EF928A8322EFC40A2309A27F") + CryptoBox.decrypt("018F51A257C11003EF1B76FA0E6B91A8F1E3FA38C76EF0C85D61BEC951645361") + this.f69431.getClass() + str2);
    }
}
