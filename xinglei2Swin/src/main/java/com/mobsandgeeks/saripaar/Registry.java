package com.mobsandgeeks.saripaar;

import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import com.mobsandgeeks.saripaar.adapter.CheckBoxBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.RadioButtonBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.RadioGroupBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.SpinnerIndexAdapter;
import com.mobsandgeeks.saripaar.adapter.TextViewDoubleAdapter;
import com.mobsandgeeks.saripaar.adapter.TextViewFloatAdapter;
import com.mobsandgeeks.saripaar.adapter.TextViewIntegerAdapter;
import com.mobsandgeeks.saripaar.adapter.TextViewStringAdapter;
import com.mobsandgeeks.saripaar.adapter.ViewDataAdapter;
import com.mobsandgeeks.saripaar.annotation.ValidateUsing;
import com.mobsandgeeks.saripaar.exception.SaripaarViolationException;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

final class Registry {
    private static final Map<Class<? extends View>, HashMap<Class<?>, ViewDataAdapter>> STOCK_ADAPTERS = new HashMap();
    private static final String TAG = "Registry";
    private Map<Class<? extends Annotation>, HashMap<Class<? extends View>, ViewDataAdapter>> mMappings = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Boolean.class, new CheckBoxBooleanAdapter());
        STOCK_ADAPTERS.put(CheckBox.class, hashMap);
        hashMap = new HashMap();
        hashMap.put(Boolean.class, new RadioButtonBooleanAdapter());
        STOCK_ADAPTERS.put(RadioButton.class, hashMap);
        hashMap = new HashMap();
        hashMap.put(Boolean.class, new RadioGroupBooleanAdapter());
        STOCK_ADAPTERS.put(RadioGroup.class, hashMap);
        hashMap = new HashMap();
        hashMap.put(Integer.class, new SpinnerIndexAdapter());
        STOCK_ADAPTERS.put(Spinner.class, hashMap);
        hashMap = new HashMap();
        hashMap.put(String.class, new TextViewStringAdapter());
        hashMap.put(Integer.class, new TextViewIntegerAdapter());
        hashMap.put(Float.class, new TextViewFloatAdapter());
        hashMap.put(Double.class, new TextViewDoubleAdapter());
        STOCK_ADAPTERS.put(TextView.class, hashMap);
    }

    Registry() {
    }

    void register(Class<? extends Annotation>... clsArr) {
        for (Class cls : clsArr) {
            assertIsValidRuleAnnotation(cls);
            Class ruleDataType = Reflector.getRuleDataType((ValidateUsing) cls.getAnnotation(ValidateUsing.class));
            HashMap hashMap = (HashMap) STOCK_ADAPTERS.get(TextView.class);
            if (hashMap != null) {
                ViewDataAdapter viewDataAdapter = (ViewDataAdapter) hashMap.get(ruleDataType);
                if (viewDataAdapter != null) {
                    register(TextView.class, ruleDataType, viewDataAdapter, cls);
                } else {
                    throw new SaripaarViolationException(String.format("Unable to find a matching adapter for `%s`, that returns a `%s`.", new Object[]{cls.getName(), ruleDataType.getName()}));
                }
            }
        }
    }

    <VIEW extends View, DATA_TYPE> void register(Class<VIEW> cls, Class<DATA_TYPE> cls2, ViewDataAdapter<VIEW, DATA_TYPE> viewDataAdapter, Class<? extends Annotation>... clsArr) {
        if (clsArr != null && clsArr.length > 0) {
            for (Class register : clsArr) {
                register(register, (Class) cls2, (Class) cls, (ViewDataAdapter) viewDataAdapter);
            }
        }
    }

    Set<Class<? extends Annotation>> getRegisteredAnnotations() {
        return this.mMappings.keySet();
    }

    <VIEW extends View> ViewDataAdapter<VIEW, ?> getDataAdapter(Class<? extends Annotation> cls, Class<VIEW> cls2) {
        HashMap hashMap = (HashMap) this.mMappings.get(cls);
        if (hashMap == null) {
            return null;
        }
        ViewDataAdapter<VIEW, ?> viewDataAdapter = (ViewDataAdapter) hashMap.get(cls2);
        return viewDataAdapter == null ? getCompatibleViewDataAdapter(hashMap, cls2) : viewDataAdapter;
    }

    private <VIEW extends View, DATA_TYPE> void register(Class<? extends Annotation> cls, Class<DATA_TYPE> cls2, Class<VIEW> cls3, ViewDataAdapter<VIEW, DATA_TYPE> viewDataAdapter) {
        assertIsValidRuleAnnotation(cls);
        assertCompatibleReturnType(cls2, viewDataAdapter);
        if (this.mMappings.containsKey(cls) != null) {
            cls2 = (HashMap) this.mMappings.get(cls);
        } else {
            cls2 = new HashMap();
            this.mMappings.put(cls, cls2);
        }
        if (cls2.containsKey(cls3)) {
            Log.w(TAG, String.format("A '%s' for '%s' has already been registered.", new Object[]{cls.getName(), cls3.getName()}));
            return;
        }
        cls2.put(cls3, viewDataAdapter);
    }

    private void assertIsValidRuleAnnotation(Class<? extends Annotation> cls) {
        if (Reflector.isAnnotated(cls, ValidateUsing.class)) {
            assertAttribute(cls, "sequence", Integer.TYPE);
            assertAttribute(cls, RED.MESSAGE, String.class);
            assertAttribute(cls, "messageResId", Integer.TYPE);
            return;
        }
        throw new IllegalArgumentException(String.format("'%s' is not annotated with '%s'.", new Object[]{cls.getName(), ValidateUsing.class.getName()}));
    }

    private void assertAttribute(Class<? extends Annotation> cls, String str, Class<?> cls2) {
        Method attributeMethod = Reflector.getAttributeMethod(cls, str);
        if (attributeMethod != null) {
            if (!cls2.equals(attributeMethod.getReturnType())) {
                throw new SaripaarViolationException(String.format("'%s' in '%s' should be of type '%s', but was '%s'.", new Object[]{str, cls.getName(), cls2.getName(), attributeMethod.getReturnType().getName()}));
            }
            return;
        }
        throw new SaripaarViolationException(String.format("'%s' requires the '%s' attribute.", new Object[]{cls.getName(), str}));
    }

    private <DATA_TYPE, VIEW extends View> void assertCompatibleReturnType(Class<DATA_TYPE> cls, ViewDataAdapter<VIEW, DATA_TYPE> viewDataAdapter) {
        if (!cls.equals(Reflector.findGetDataMethod(viewDataAdapter.getClass()).getReturnType())) {
            throw new IllegalArgumentException(String.format("'%s' returns '%s', but expecting '%s'.", new Object[]{viewDataAdapter.getClass().getName(), Reflector.findGetDataMethod(viewDataAdapter.getClass()).getReturnType().getName(), cls.getName()}));
        }
    }

    private <VIEW extends View> ViewDataAdapter getCompatibleViewDataAdapter(HashMap<Class<? extends View>, ViewDataAdapter> hashMap, Class<VIEW> cls) {
        ViewDataAdapter viewDataAdapter = null;
        for (Class cls2 : hashMap.keySet()) {
            if (cls2.isAssignableFrom(cls)) {
                viewDataAdapter = (ViewDataAdapter) hashMap.get(cls2);
            }
        }
        return viewDataAdapter;
    }
}
