package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.MemberKindCheck.Member;
import kotlin.reflect.jvm.internal.impl.util.MemberKindCheck.MemberOrExtension;
import kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsBoolean;
import kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsInt;
import kotlin.reflect.jvm.internal.impl.util.ReturnsCheck.ReturnsUnit;
import kotlin.reflect.jvm.internal.impl.util.ValueParameterCountCheck.AtLeast;
import kotlin.reflect.jvm.internal.impl.util.ValueParameterCountCheck.Equals;
import kotlin.reflect.jvm.internal.impl.util.ValueParameterCountCheck.NoValueParameters;
import kotlin.reflect.jvm.internal.impl.util.ValueParameterCountCheck.SingleValueParameter;
import org.jetbrains.annotations.NotNull;

public final class OperatorChecks extends AbstractModifierChecks {
    public static final OperatorChecks INSTANCE = new OperatorChecks();
    @NotNull
    private static final List<Checks> checks;

    static {
        Object[] objArr = new Checks[18];
        objArr[0] = new Checks(OperatorNameConventions.GET, new Check[]{MemberOrExtension.INSTANCE, new AtLeast(1)}, null, 4, null);
        objArr[1] = new Checks(OperatorNameConventions.SET, new Check[]{MemberOrExtension.INSTANCE, new AtLeast(2)}, OperatorChecks$checks$1.INSTANCE);
        objArr[2] = new Checks(OperatorNameConventions.GET_VALUE, new Check[]{MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new AtLeast(2), IsKPropertyCheck.INSTANCE}, null, 4, null);
        objArr[3] = new Checks(OperatorNameConventions.SET_VALUE, new Check[]{MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new AtLeast(3), IsKPropertyCheck.INSTANCE}, null, 4, null);
        objArr[4] = new Checks(OperatorNameConventions.PROVIDE_DELEGATE, new Check[]{MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new Equals(2), IsKPropertyCheck.INSTANCE}, null, 4, null);
        objArr[5] = new Checks(OperatorNameConventions.INVOKE, new Check[]{MemberOrExtension.INSTANCE}, null, 4, null);
        objArr[6] = new Checks(OperatorNameConventions.CONTAINS, new Check[]{MemberOrExtension.INSTANCE, SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, ReturnsBoolean.INSTANCE}, null, 4, null);
        objArr[7] = new Checks(OperatorNameConventions.ITERATOR, new Check[]{MemberOrExtension.INSTANCE, NoValueParameters.INSTANCE}, null, 4, null);
        objArr[8] = new Checks(OperatorNameConventions.NEXT, new Check[]{MemberOrExtension.INSTANCE, NoValueParameters.INSTANCE}, null, 4, null);
        objArr[9] = new Checks(OperatorNameConventions.HAS_NEXT, new Check[]{MemberOrExtension.INSTANCE, NoValueParameters.INSTANCE, ReturnsBoolean.INSTANCE}, null, 4, null);
        objArr[10] = new Checks(OperatorNameConventions.RANGE_TO, new Check[]{MemberOrExtension.INSTANCE, SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE}, null, 4, null);
        objArr[11] = new Checks(OperatorNameConventions.EQUALS, new Check[]{Member.INSTANCE}, OperatorChecks$checks$2.INSTANCE);
        objArr[12] = new Checks(OperatorNameConventions.COMPARE_TO, new Check[]{MemberOrExtension.INSTANCE, ReturnsInt.INSTANCE, SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE}, null, 4, null);
        objArr[13] = new Checks(OperatorNameConventions.BINARY_OPERATION_NAMES, new Check[]{MemberOrExtension.INSTANCE, SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE}, null, 4, null);
        objArr[14] = new Checks(OperatorNameConventions.SIMPLE_UNARY_OPERATION_NAMES, new Check[]{MemberOrExtension.INSTANCE, NoValueParameters.INSTANCE}, null, 4, null);
        objArr[15] = new Checks(CollectionsKt__CollectionsKt.listOf(new Name[]{OperatorNameConventions.INC, OperatorNameConventions.DEC}), new Check[]{MemberOrExtension.INSTANCE}, OperatorChecks$checks$3.INSTANCE);
        objArr[16] = new Checks(OperatorNameConventions.ASSIGNMENT_OPERATIONS, new Check[]{MemberOrExtension.INSTANCE, ReturnsUnit.INSTANCE, SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE}, null, 4, null);
        objArr[17] = new Checks(OperatorNameConventions.COMPONENT_REGEX, new Check[]{MemberOrExtension.INSTANCE, NoValueParameters.INSTANCE}, null, 4, null);
        checks = CollectionsKt__CollectionsKt.listOf(objArr);
    }

    private OperatorChecks() {
    }

    @NotNull
    public List<Checks> getChecks$descriptors() {
        return checks;
    }
}
