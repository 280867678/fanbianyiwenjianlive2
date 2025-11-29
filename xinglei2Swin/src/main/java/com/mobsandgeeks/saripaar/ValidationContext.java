package com.mobsandgeeks.saripaar;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.mobsandgeeks.saripaar.adapter.ViewDataAdapter;
import com.mobsandgeeks.saripaar.annotation.ValidateUsing;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ValidationContext {
    private Context mContext;
    private Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> mViewRulesMap;

    ValidationContext(Context context) {
        this.mContext = context;
    }

    public List<View> getAnnotatedViews(Class<? extends Annotation> cls) {
        assertNotNull(cls, "saripaarAnnotation");
        assertIsRegisteredAnnotation(cls);
        cls = getRuleClass(cls);
        List<View> arrayList = new ArrayList();
        for (View view : this.mViewRulesMap.keySet()) {
            Iterator it = ((ArrayList) this.mViewRulesMap.get(view)).iterator();
            while (it.hasNext()) {
                Object obj = (!cls.equals(((Rule) ((Pair) it.next()).first).getClass()) || arrayList.contains(view)) ? null : 1;
                if (obj != null) {
                    arrayList.add(view);
                }
            }
        }
        return arrayList;
    }

    public Object getData(View view, Class<? extends Annotation> cls) {
        assertNotNull(view, "view");
        assertNotNull(cls, "saripaarAnnotation");
        ArrayList arrayList = (ArrayList) this.mViewRulesMap.get(view);
        cls = getRuleClass(cls);
        Iterator it = arrayList.iterator();
        Object obj = null;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (cls.equals(((Rule) pair.first).getClass())) {
                try {
                    obj = ((ViewDataAdapter) pair.second).getData(view);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return obj;
    }

    public Context getContext() {
        return this.mContext;
    }

    void setViewRulesMap(Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> map) {
        this.mViewRulesMap = map;
    }

    private void assertNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("'%s' cannot be null.", new Object[]{str}));
        }
    }

    private void assertIsRegisteredAnnotation(Class<? extends Annotation> cls) {
        if (!Validator.isSaripaarAnnotation(cls)) {
            throw new IllegalArgumentException(String.format("%s is not a registered Saripaar annotation.", new Object[]{cls.getName()}));
        }
    }

    private Class<? extends AnnotationRule> getRuleClass(Class<? extends Annotation> cls) {
        return ((ValidateUsing) cls.getAnnotation(ValidateUsing.class)).value();
    }
}
