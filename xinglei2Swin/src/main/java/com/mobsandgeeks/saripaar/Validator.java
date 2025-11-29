package com.mobsandgeeks.saripaar;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.AsyncTask;
import android.os.AsyncTask.Status;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import com.mobsandgeeks.saripaar.adapter.CheckBoxBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.RadioButtonBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.RadioGroupBooleanAdapter;
import com.mobsandgeeks.saripaar.adapter.SpinnerIndexAdapter;
import com.mobsandgeeks.saripaar.adapter.ViewDataAdapter;
import com.mobsandgeeks.saripaar.annotation.AssertFalse;
import com.mobsandgeeks.saripaar.annotation.AssertTrue;
import com.mobsandgeeks.saripaar.annotation.Checked;
import com.mobsandgeeks.saripaar.annotation.ConfirmEmail;
import com.mobsandgeeks.saripaar.annotation.ConfirmPassword;
import com.mobsandgeeks.saripaar.annotation.CreditCard;
import com.mobsandgeeks.saripaar.annotation.DecimalMax;
import com.mobsandgeeks.saripaar.annotation.DecimalMin;
import com.mobsandgeeks.saripaar.annotation.Digits;
import com.mobsandgeeks.saripaar.annotation.Domain;
import com.mobsandgeeks.saripaar.annotation.Email;
import com.mobsandgeeks.saripaar.annotation.Future;
import com.mobsandgeeks.saripaar.annotation.IpAddress;
import com.mobsandgeeks.saripaar.annotation.Isbn;
import com.mobsandgeeks.saripaar.annotation.Length;
import com.mobsandgeeks.saripaar.annotation.Max;
import com.mobsandgeeks.saripaar.annotation.Min;
import com.mobsandgeeks.saripaar.annotation.NotEmpty;
import com.mobsandgeeks.saripaar.annotation.Optional;
import com.mobsandgeeks.saripaar.annotation.Order;
import com.mobsandgeeks.saripaar.annotation.Password;
import com.mobsandgeeks.saripaar.annotation.Past;
import com.mobsandgeeks.saripaar.annotation.Pattern;
import com.mobsandgeeks.saripaar.annotation.Select;
import com.mobsandgeeks.saripaar.annotation.Url;
import com.mobsandgeeks.saripaar.annotation.ValidateUsing;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Validator {
    private static final Registry SARIPAAR_REGISTRY = new Registry();
    private AsyncValidationTask mAsyncValidationTask;
    private Object mController;
    private Map<View, ArrayList<Pair<Annotation, ViewDataAdapter>>> mOptionalViewsMap;
    private boolean mOrderedFields;
    private final Map<Class<? extends View>, HashMap<Class<?>, ViewDataAdapter>> mRegisteredAdaptersMap = new HashMap();
    private SequenceComparator mSequenceComparator;
    private boolean mValidateInvisibleViews;
    private ValidationContext mValidationContext;
    private ValidationListener mValidationListener;
    private Mode mValidationMode;
    private Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> mViewRulesMap;
    private ViewValidatedAction mViewValidatedAction;
    private Handler mViewValidatedActionHandler;

    private class AsyncValidationTask extends AsyncTask<Void, Void, ValidationReport> {
        private boolean mOrderedRules;
        private String mReasonSuffix;
        private View mView;

        AsyncValidationTask(View view, boolean z, String str) {
            this.mView = view;
            this.mOrderedRules = z;
            this.mReasonSuffix = str;
        }

        protected ValidationReport doInBackground(Void... voidArr) {
            return Validator.this.validateTill(this.mView, this.mOrderedRules, this.mReasonSuffix);
        }

        protected void onPostExecute(ValidationReport validationReport) {
            Validator.this.triggerValidationListenerCallback(validationReport);
        }
    }

    public enum Mode {
        BURST,
        IMMEDIATE
    }

    public interface ValidationListener {
        void onValidationFailed(List<ValidationError> list);

        void onValidationSucceeded();
    }

    static class ValidationReport {
        List<ValidationError> errors;
        boolean hasMoreErrors;

        ValidationReport(List<ValidationError> list, boolean z) {
            this.errors = list;
            this.hasMoreErrors = z;
        }
    }

    public interface ViewValidatedAction {
        void onAllRulesPassed(View view);
    }

    static {
        SARIPAAR_REGISTRY.register(CheckBox.class, Boolean.class, new CheckBoxBooleanAdapter(), AssertFalse.class, AssertTrue.class, Checked.class);
        SARIPAAR_REGISTRY.register(RadioGroup.class, Boolean.class, new RadioGroupBooleanAdapter(), Checked.class);
        SARIPAAR_REGISTRY.register(RadioButton.class, Boolean.class, new RadioButtonBooleanAdapter(), AssertFalse.class, AssertTrue.class, Checked.class);
        SARIPAAR_REGISTRY.register(Spinner.class, Integer.class, new SpinnerIndexAdapter(), Select.class);
        SARIPAAR_REGISTRY.register(DecimalMax.class, DecimalMin.class);
        SARIPAAR_REGISTRY.register(Max.class, Min.class);
        SARIPAAR_REGISTRY.register(ConfirmEmail.class, ConfirmPassword.class, CreditCard.class, Digits.class, Domain.class, Email.class, Future.class, IpAddress.class, Isbn.class, Length.class, NotEmpty.class, Password.class, Past.class, Pattern.class, Url.class);
    }

    public Validator(Object obj) {
        assertNotNull(obj, "controller");
        this.mController = obj;
        this.mValidationMode = Mode.BURST;
        this.mSequenceComparator = new SequenceComparator();
        this.mViewValidatedAction = new DefaultViewValidatedAction();
        if (obj instanceof Activity) {
            this.mValidationContext = new ValidationContext((Activity) obj);
        } else if (VERSION.SDK_INT >= 11 && (obj instanceof Fragment)) {
            this.mValidationContext = new ValidationContext(((Fragment) obj).getActivity());
        }
    }

    public static void registerAnnotation(Class<? extends Annotation> cls) {
        SARIPAAR_REGISTRY.register(cls);
    }

    public static <VIEW extends View> void registerAnnotation(Class<? extends Annotation> cls, Class<VIEW> cls2, ViewDataAdapter<VIEW, ?> viewDataAdapter) {
        Class ruleDataType = Reflector.getRuleDataType((ValidateUsing) cls.getAnnotation(ValidateUsing.class));
        SARIPAAR_REGISTRY.register((Class) cls2, ruleDataType, (ViewDataAdapter) viewDataAdapter, cls);
    }

    public <VIEW extends View, DATA_TYPE> void registerAdapter(Class<VIEW> cls, ViewDataAdapter<VIEW, DATA_TYPE> viewDataAdapter) {
        assertNotNull(cls, "viewType");
        assertNotNull(viewDataAdapter, "viewDataAdapter");
        HashMap hashMap = (HashMap) this.mRegisteredAdaptersMap.get(cls);
        if (hashMap == null) {
            hashMap = new HashMap();
            this.mRegisteredAdaptersMap.put(cls, hashMap);
        }
        hashMap.put(Reflector.findGetDataMethod(viewDataAdapter.getClass()).getReturnType(), viewDataAdapter);
    }

    public void setValidationListener(ValidationListener validationListener) {
        assertNotNull(validationListener, "validationListener");
        this.mValidationListener = validationListener;
    }

    public void setViewValidatedAction(ViewValidatedAction viewValidatedAction) {
        this.mViewValidatedAction = viewValidatedAction;
    }

    public void setValidationMode(Mode mode) {
        assertNotNull(mode, "validationMode");
        this.mValidationMode = mode;
    }

    public Mode getValidationMode() {
        return this.mValidationMode;
    }

    public void validateInvisibleViews(boolean z) {
        this.mValidateInvisibleViews = z;
    }

    public void validate() {
        validate(false);
    }

    public void validateBefore(View view) {
        validateBefore(view, false);
    }

    public void validateTill(View view) {
        validateTill(view, false);
    }

    public void validate(boolean z) {
        createRulesSafelyAndLazily(false);
        View lastView = getLastView();
        if (Mode.BURST.equals(this.mValidationMode)) {
            validateUnorderedFieldsWithCallbackTill(lastView, z);
        } else if (Mode.IMMEDIATE.equals(this.mValidationMode)) {
            validateOrderedFieldsWithCallbackTill(lastView, String.format("in %s mode.", new Object[]{Mode.IMMEDIATE.toString()}), z);
        } else {
            throw new RuntimeException("This should never happen!");
        }
    }

    public void validateBefore(View view, boolean z) {
        createRulesSafelyAndLazily(false);
        validateOrderedFieldsWithCallbackTill(getViewBefore(view), "when using 'validateBefore(View)'.", z);
    }

    public void validateTill(View view, boolean z) {
        validateOrderedFieldsWithCallbackTill(view, "when using 'validateTill(View)'.", z);
    }

    public boolean isValidating() {
        AsyncTask asyncTask = this.mAsyncValidationTask;
        return (asyncTask == null || asyncTask.getStatus() == Status.FINISHED) ? false : true;
    }

    public boolean cancelAsync() {
        AsyncTask asyncTask = this.mAsyncValidationTask;
        if (asyncTask == null) {
            return false;
        }
        boolean cancel = asyncTask.cancel(true);
        this.mAsyncValidationTask = null;
        return cancel;
    }

    public <VIEW extends View> void put(VIEW view, QuickRule<VIEW>... quickRuleArr) {
        assertNotNull(view, "view");
        assertNotNull(quickRuleArr, "quickRules");
        if (quickRuleArr.length != 0) {
            if (this.mValidationContext == null) {
                this.mValidationContext = new ValidationContext(view.getContext());
            }
            createRulesSafelyAndLazily(true);
            int i = 0;
            if (this.mOrderedFields) {
                if (!this.mViewRulesMap.containsKey(view)) {
                    throw new IllegalStateException(String.format("All fields are ordered, so this `%s` should be ordered too, declare the view as a field and add the `@Order` annotation.", new Object[]{view.getClass().getName()}));
                }
            }
            List list = (ArrayList) this.mViewRulesMap.get(view);
            if (list == null) {
                list = new ArrayList();
            }
            int length = quickRuleArr.length;
            while (i < length) {
                Object obj = quickRuleArr[i];
                if (obj != null) {
                    list.add(new Pair(obj, null));
                }
                i++;
            }
            Collections.sort(list, this.mSequenceComparator);
            this.mViewRulesMap.put(view, list);
            return;
        }
        throw new IllegalArgumentException("'quickRules' cannot be empty.");
    }

    public void removeRules(View view) {
        assertNotNull(view, "view");
        if (this.mViewRulesMap == null) {
            createRulesSafelyAndLazily(false);
        }
        this.mViewRulesMap.remove(view);
    }

    static boolean isSaripaarAnnotation(Class<? extends Annotation> cls) {
        return SARIPAAR_REGISTRY.getRegisteredAnnotations().contains(cls);
    }

    private static void assertNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("'%s' cannot be null.", new Object[]{str}));
        }
    }

    private void createRulesSafelyAndLazily(boolean z) {
        if (this.mViewRulesMap == null) {
            this.mViewRulesMap = createRules(getSaripaarAnnotatedFields(this.mController.getClass()));
            this.mValidationContext.setViewRulesMap(this.mViewRulesMap);
        }
        if (!z) {
            if (!this.mViewRulesMap.size()) {
                throw new IllegalStateException("No rules found. You must have at least one rule to validate. If you are using custom annotations, make sure that you have registered them using the 'Validator.register()' method.");
            }
        }
    }

    private List<Field> getSaripaarAnnotatedFields(Class<?> cls) {
        Set registeredAnnotations = SARIPAAR_REGISTRY.getRegisteredAnnotations();
        List<Field> arrayList = new ArrayList();
        cls = getControllerViewFields(cls);
        int size = cls.size();
        for (int i = 0; i < size; i++) {
            Field field = (Field) cls.get(i);
            if (isSaripaarAnnotatedField(field, registeredAnnotations)) {
                arrayList.add(field);
            }
        }
        cls = new SaripaarFieldsComparator();
        Collections.sort(arrayList, cls);
        boolean z = true;
        if (arrayList.size() == 1) {
            if (((Field) arrayList.get(0)).getAnnotation(Order.class) != null) {
                this.mOrderedFields = z;
                return arrayList;
            }
        } else if (!(arrayList.size() == 0 || cls.areOrderedFields() == null)) {
            this.mOrderedFields = z;
            return arrayList;
        }
        z = false;
        this.mOrderedFields = z;
        return arrayList;
    }

    private List<Field> getControllerViewFields(Class<?> cls) {
        List<Field> arrayList = new ArrayList();
        arrayList.addAll(getViewFields(cls));
        for (cls = cls.getSuperclass(); !cls.equals(Object.class); cls = cls.getSuperclass()) {
            Collection viewFields = getViewFields(cls);
            if (viewFields.size() > 0) {
                arrayList.addAll(viewFields);
            }
        }
        return arrayList;
    }

    private List<Field> getViewFields(Class<?> cls) {
        List<Field> arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            if (View.class.isAssignableFrom(field.getType())) {
                arrayList.add(field);
            }
        }
        return arrayList;
    }

    private boolean isSaripaarAnnotatedField(Field field, Set<Class<? extends Annotation>> set) {
        boolean z;
        Object obj = field.getAnnotation(Order.class) != null ? 1 : null;
        if (obj == null) {
            z = false;
            for (Annotation annotationType : field.getAnnotations()) {
                z = set.contains(annotationType.annotationType());
                if (z) {
                    break;
                }
            }
        } else {
            z = false;
        }
        if (obj != null) {
            return true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    private Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> createRules(List<Field> list) {
        Validator validator = this;
        Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> linkedHashMap = new LinkedHashMap();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Field field = (Field) list.get(i);
            List arrayList = new ArrayList();
            Annotation[] annotations = field.getAnnotations();
            boolean hasOptionalAnnotation = hasOptionalAnnotation(annotations);
            if (hasOptionalAnnotation && validator.mOptionalViewsMap == null) {
                validator.mOptionalViewsMap = new HashMap();
            }
            View view = getView(field);
            for (Annotation annotation : annotations) {
                if (isSaripaarAnnotation(annotation.annotationType())) {
                    Pair ruleAdapterPair = getRuleAdapterPair(annotation, field);
                    arrayList.add(ruleAdapterPair);
                    if (hasOptionalAnnotation) {
                        ArrayList arrayList2 = (ArrayList) validator.mOptionalViewsMap.get(view);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(new Pair(annotation, ruleAdapterPair.second));
                        validator.mOptionalViewsMap.put(view, arrayList2);
                    }
                }
            }
            Collections.sort(arrayList, validator.mSequenceComparator);
            linkedHashMap.put(view, arrayList);
        }
        return linkedHashMap;
    }

    private boolean hasOptionalAnnotation(Annotation[] annotationArr) {
        if (annotationArr != null && annotationArr.length > 0) {
            for (Annotation annotationType : annotationArr) {
                if (Optional.class.equals(annotationType.annotationType())) {
                    return 1;
                }
            }
        }
        return false;
    }

    private Pair<Rule, ViewDataAdapter> getRuleAdapterPair(Annotation annotation, Field field) {
        Class annotationType = annotation.annotationType();
        Class type = field.getType();
        ViewDataAdapter dataAdapter = getDataAdapter(annotationType, type, Reflector.getRuleDataType(annotation));
        if (dataAdapter != null) {
            if (this.mValidationContext == null) {
                this.mValidationContext = new ValidationContext(getContext(field));
            }
            return new Pair(Reflector.instantiateRule(getRuleType(annotation), annotation, this.mValidationContext), dataAdapter);
        }
        annotation = type.getName();
        throw new UnsupportedOperationException(String.format("To use '%s' on '%s', register a '%s' that returns a '%s' from the '%s'.", new Object[]{annotationType.getName(), annotation, ViewDataAdapter.class.getName(), r2.getName(), annotation}));
    }

    private ViewDataAdapter getDataAdapter(Class<? extends Annotation> cls, Class<?> cls2, Class<?> cls3) {
        cls = SARIPAAR_REGISTRY.getDataAdapter(cls, cls2);
        if (cls != null) {
            return cls;
        }
        HashMap hashMap = (HashMap) this.mRegisteredAdaptersMap.get(cls2);
        return hashMap != null ? (ViewDataAdapter) hashMap.get(cls3) : null;
    }

    private Context getContext(Field field) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return ((View) field.get(this.mController)).getContext();
        } catch (Field field2) {
            field2.printStackTrace();
            return null;
        }
    }

    private Class<? extends AnnotationRule> getRuleType(Annotation annotation) {
        ValidateUsing validateUsing = (ValidateUsing) annotation.annotationType().getAnnotation(ValidateUsing.class);
        return validateUsing != null ? validateUsing.value() : null;
    }

    private View getView(Field field) {
        View view;
        try {
            field.setAccessible(true);
            view = (View) field.get(this.mController);
            if (view != null) {
                return view;
            }
            try {
                throw new IllegalStateException(String.format("'%s %s' is null.", new Object[]{field.getType().getSimpleName(), field.getName()}));
            } catch (IllegalArgumentException e) {
                field = e;
                field.printStackTrace();
                return view;
            } catch (IllegalAccessException e2) {
                field = e2;
                field.printStackTrace();
                return view;
            }
        } catch (IllegalArgumentException e3) {
            field = e3;
            view = null;
            field.printStackTrace();
            return view;
        } catch (IllegalAccessException e4) {
            field = e4;
            view = null;
            field.printStackTrace();
            return view;
        }
    }

    private void validateUnorderedFieldsWithCallbackTill(View view, boolean z) {
        validateFieldsWithCallbackTill(view, false, null, z);
    }

    private void validateOrderedFieldsWithCallbackTill(View view, String str, boolean z) {
        validateFieldsWithCallbackTill(view, true, str, z);
    }

    private void validateFieldsWithCallbackTill(View view, boolean z, String str, boolean z2) {
        createRulesSafelyAndLazily(false);
        if (z2) {
            z2 = this.mAsyncValidationTask;
            if (z2) {
                z2.cancel(true);
            }
            this.mAsyncValidationTask = new AsyncValidationTask(view, z, str);
            this.mAsyncValidationTask.execute(false);
            return;
        }
        triggerValidationListenerCallback(validateTill(view, z, str));
    }

    private synchronized ValidationReport validateTill(View view, boolean z, String str) {
        if (z) {
            assertOrderedFields(this.mOrderedFields, str);
        }
        assertNotNull(this.mValidationListener, "validationListener");
        return getValidationReport(view, this.mViewRulesMap, this.mValidationMode);
    }

    private void triggerValidationListenerCallback(ValidationReport validationReport) {
        List list = validationReport.errors;
        if (list.size() == 0 && validationReport.hasMoreErrors == null) {
            this.mValidationListener.onValidationSucceeded();
        } else {
            this.mValidationListener.onValidationFailed(list);
        }
    }

    private void assertOrderedFields(boolean z, String str) {
        if (!z) {
            z = new StringBuilder();
            z.append("Rules are unordered, all view fields should be ordered using the '@Order' annotation ");
            z.append(str);
            throw new IllegalStateException(z.toString());
        }
    }

    private ValidationReport getValidationReport(View view, Map<View, ArrayList<Pair<Rule, ViewDataAdapter>>> map, Mode mode) {
        Validator validator = this;
        View view2 = view;
        List arrayList = new ArrayList();
        Set<View> keySet = map.keySet();
        Object obj = view2 != null ? 1 : null;
        Object obj2 = obj;
        boolean z = false;
        loop0:
        for (View view3 : keySet) {
            List list = (List) map.get(view3);
            Map map2 = validator.mOptionalViewsMap;
            Object obj3 = (map2 == null || !map2.containsKey(view3)) ? null : 1;
            if (obj3 == null || !containsOptionalValue(view3)) {
                Mode mode2;
                List list2 = null;
                int size = list.size();
                Object obj4 = obj2;
                boolean z2 = z;
                for (int i = 0; i < size; i++) {
                    int isEnabled = view3.isEnabled() ^ 1;
                    Object obj5 = (view3.isShown() || validator.mValidateInvisibleViews) ? null : 1;
                    if (isEnabled == 0) {
                        if (obj5 == null) {
                            Pair pair = (Pair) list.get(i);
                            Rule validateViewWithRule = validateViewWithRule(view3, (Rule) pair.first, (ViewDataAdapter) pair.second);
                            obj5 = i + 1 == size ? 1 : null;
                            if (validateViewWithRule != null) {
                                if (obj4 != null) {
                                    if (list2 == null) {
                                        list2 = new ArrayList();
                                        arrayList.add(new ValidationError(view3, list2));
                                    }
                                    list2.add(validateViewWithRule);
                                } else {
                                    z2 = true;
                                }
                                if (Mode.IMMEDIATE.equals(mode) && obj5 != null) {
                                    z = z2;
                                    break loop0;
                                }
                            }
                            mode2 = mode;
                            if (view3.equals(view2) && obj5 != null) {
                                obj4 = null;
                            }
                        }
                    }
                    mode2 = mode;
                }
                mode2 = mode;
                Object obj6 = ((list2 == null || list2.size() == 0) && !z2) ? 1 : null;
                if (obj6 != null) {
                    ViewValidatedAction viewValidatedAction = validator.mViewValidatedAction;
                    if (viewValidatedAction != null) {
                        triggerViewValidatedCallback(viewValidatedAction, view3);
                    }
                }
                z = z2;
                obj2 = obj4;
            }
        }
        return new ValidationReport(arrayList, z);
    }

    private boolean containsOptionalValue(View view) {
        ArrayList arrayList = (ArrayList) this.mOptionalViewsMap.get(view);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) arrayList.get(i);
            if (((ViewDataAdapter) pair.second).containsOptionalValue(view, (Annotation) pair.first)) {
                return true;
            }
        }
        return false;
    }

    private Rule validateViewWithRule(View view, Rule rule, ViewDataAdapter viewDataAdapter) {
        boolean z = false;
        if (rule instanceof AnnotationRule) {
            try {
                z = rule.isValid(viewDataAdapter.getData(view));
            } catch (View view2) {
                view2.printStackTrace();
            }
        } else if ((rule instanceof QuickRule) != null) {
            z = rule.isValid(view2);
        }
        return z ? null : rule;
    }

    private void triggerViewValidatedCallback(final ViewValidatedAction viewValidatedAction, final View view) {
        if ((Looper.myLooper() == Looper.getMainLooper() ? 1 : null) != null) {
            viewValidatedAction.onAllRulesPassed(view);
        } else {
            runOnMainThread(new Runnable() {
                public void run() {
                    viewValidatedAction.onAllRulesPassed(view);
                }
            });
        }
    }

    private void runOnMainThread(Runnable runnable) {
        if (this.mViewValidatedActionHandler == null) {
            this.mViewValidatedActionHandler = new Handler(Looper.getMainLooper());
        }
        this.mViewValidatedActionHandler.post(runnable);
    }

    private View getLastView() {
        View view = null;
        for (View view2 : this.mViewRulesMap.keySet()) {
        }
        return view;
    }

    private View getViewBefore(View view) {
        ArrayList arrayList = new ArrayList(this.mViewRulesMap.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (((View) arrayList.get(i)) != view) {
                i++;
            } else if (i > 0) {
                return (View) arrayList.get(i - 1);
            } else {
                return null;
            }
        }
        return null;
    }
}
