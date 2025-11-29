package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {
    private final Map<Name, JavaField> fields;
    @NotNull
    private final JavaClass jClass;
    private final Function1<JavaMember, Boolean> memberFilter;
    private final Function1<JavaMethod, Boolean> methodFilter = new ClassDeclaredMemberIndex$methodFilter$1(this);
    private final Map<Name, List<JavaMethod>> methods;

    public ClassDeclaredMemberIndex(@NotNull JavaClass javaClass, @NotNull Function1<? super JavaMember, Boolean> function1) {
        Intrinsics.checkNotNullParameter(javaClass, "jClass");
        Intrinsics.checkNotNullParameter(function1, "memberFilter");
        this.jClass = javaClass;
        this.memberFilter = function1;
        javaClass = SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.jClass.getMethods()), this.methodFilter);
        function1 = new LinkedHashMap();
        for (Object next : javaClass) {
            Name name = ((JavaMethod) next).getName();
            ArrayList arrayList = function1.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                function1.put(name, arrayList);
            }
            arrayList.add(next);
        }
        this.methods = function1;
        javaClass = SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.jClass.getFields()), this.memberFilter);
        function1 = new LinkedHashMap();
        for (Object next2 : javaClass) {
            function1.put(((JavaField) next2).getName(), next2);
        }
        this.fields = function1;
    }

    @NotNull
    public Collection<JavaMethod> findMethodsByName(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) this.methods.get(name);
        return list != null ? list : CollectionsKt__CollectionsKt.emptyList();
    }

    @NotNull
    public Set<Name> getMethodNames() {
        Sequence<JavaMethod> filter = SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.jClass.getMethods()), this.methodFilter);
        Object linkedHashSet = new LinkedHashSet();
        for (JavaMethod name : filter) {
            linkedHashSet.add(name.getName());
        }
        return linkedHashSet;
    }

    @Nullable
    public JavaField findFieldByName(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (JavaField) this.fields.get(name);
    }

    @NotNull
    public Set<Name> getFieldNames() {
        Sequence<JavaField> filter = SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.jClass.getFields()), this.memberFilter);
        Object linkedHashSet = new LinkedHashSet();
        for (JavaField name : filter) {
            linkedHashSet.add(name.getName());
        }
        return linkedHashSet;
    }
}
