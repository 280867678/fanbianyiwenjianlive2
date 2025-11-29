package org.fourthline.cling.binding.xml;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;
import org.fourthline.cling.binding.staging.MutableAction;
import org.fourthline.cling.binding.staging.MutableActionArgument;
import org.fourthline.cling.binding.staging.MutableAllowedValueRange;
import org.fourthline.cling.binding.staging.MutableService;
import org.fourthline.cling.binding.staging.MutableStateVariable;
import org.fourthline.cling.binding.xml.Descriptor.Service.ATTRIBUTE;
import org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.meta.StateVariableEventDetails;
import org.fourthline.cling.model.types.CustomDatatype;
import org.fourthline.cling.model.types.Datatype.Builtin;
import org.seamless.xml.SAXParser;
import org.seamless.xml.SAXParser.Handler;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public class UDA10ServiceDescriptorBinderSAXImpl extends UDA10ServiceDescriptorBinderImpl {
    private static Logger log = Logger.getLogger(ServiceDescriptorBinder.class.getName());

    /* renamed from: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT = new int[ELEMENT.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT = r0;
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.name;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.direction;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.relatedStateVariable;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.retval;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.dataType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.defaultValue;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.allowedValue;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.minimum;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.maximum;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT.step;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.1.<clinit>():void");
        }
    }

    protected static class ServiceDescriptorHandler<I> extends Handler<I> {
        public void endElement(ELEMENT element) throws SAXException {
        }

        public boolean isLastElement(ELEMENT element) {
            return false;
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
        }

        public ServiceDescriptorHandler(I i) {
            super(i);
        }

        public ServiceDescriptorHandler(I i, SAXParser sAXParser) {
            super(i, sAXParser);
        }

        public ServiceDescriptorHandler(I i, ServiceDescriptorHandler serviceDescriptorHandler) {
            super(i, serviceDescriptorHandler);
        }

        public ServiceDescriptorHandler(I i, SAXParser sAXParser, ServiceDescriptorHandler serviceDescriptorHandler) {
            super(i, sAXParser, serviceDescriptorHandler);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            str = ELEMENT.valueOrNullOf(str2);
            if (str != null) {
                startElement(str, attributes);
            }
        }

        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            str = ELEMENT.valueOrNullOf(str2);
            if (str != null) {
                endElement(str);
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            str = ELEMENT.valueOrNullOf(str2);
            return (str == null || isLastElement(str) == null) ? null : true;
        }
    }

    protected static class ActionArgumentHandler extends ServiceDescriptorHandler<MutableActionArgument> {
        public static final ELEMENT EL = ELEMENT.argument;

        public ActionArgumentHandler(MutableActionArgument mutableActionArgument, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) mutableActionArgument, serviceDescriptorHandler);
        }

        public void endElement(org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT r4) throws org.xml.sax.SAXException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;
            r4 = r4.ordinal();
            r4 = r0[r4];
            r0 = 1;
            if (r4 == r0) goto L_0x0065;
        L_0x000b:
            r1 = 2;
            if (r4 == r1) goto L_0x002b;
        L_0x000e:
            r1 = 3;
            if (r4 == r1) goto L_0x001e;
        L_0x0011:
            r1 = 4;
            if (r4 == r1) goto L_0x0015;
        L_0x0014:
            goto L_0x0071;
        L_0x0015:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableActionArgument) r4;
            r4.retval = r0;
            goto L_0x0071;
        L_0x001e:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableActionArgument) r4;
            r0 = r3.getCharacters();
            r4.relatedStateVariable = r0;
            goto L_0x0071;
        L_0x002b:
            r4 = r3.getCharacters();
            r0 = r3.getInstance();	 Catch:{ IllegalArgumentException -> 0x0042 }
            r0 = (org.fourthline.cling.binding.staging.MutableActionArgument) r0;	 Catch:{ IllegalArgumentException -> 0x0042 }
            r1 = java.util.Locale.ROOT;	 Catch:{ IllegalArgumentException -> 0x0042 }
            r1 = r4.toUpperCase(r1);	 Catch:{ IllegalArgumentException -> 0x0042 }
            r1 = org.fourthline.cling.model.meta.ActionArgument.Direction.valueOf(r1);	 Catch:{ IllegalArgumentException -> 0x0042 }
            r0.direction = r1;	 Catch:{ IllegalArgumentException -> 0x0042 }
            goto L_0x0071;
        L_0x0042:
            r0 = org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.log;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "UPnP specification violation: Invalid action argument direction, assuming 'IN': ";
            r1.append(r2);
            r1.append(r4);
            r4 = r1.toString();
            r0.warning(r4);
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableActionArgument) r4;
            r0 = org.fourthline.cling.model.meta.ActionArgument.Direction.IN;
            r4.direction = r0;
            goto L_0x0071;
        L_0x0065:
            r4 = r3.getInstance();
            r4 = (org.fourthline.cling.binding.staging.MutableActionArgument) r4;
            r0 = r3.getCharacters();
            r4.name = r0;
        L_0x0071:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.ActionArgumentHandler.endElement(org.fourthline.cling.binding.xml.Descriptor$Service$ELEMENT):void");
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class ActionArgumentListHandler extends ServiceDescriptorHandler<List<MutableActionArgument>> {
        public static final ELEMENT EL = ELEMENT.argumentList;

        public ActionArgumentListHandler(List<MutableActionArgument> list, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) list, serviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(ActionArgumentHandler.EL) != null) {
                element = new MutableActionArgument();
                ((List) getInstance()).add(element);
                attributes = new ActionArgumentHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class ActionHandler extends ServiceDescriptorHandler<MutableAction> {
        public static final ELEMENT EL = ELEMENT.action;

        public ActionHandler(MutableAction mutableAction, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) mutableAction, serviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(ActionArgumentListHandler.EL) != null) {
                element = new ArrayList();
                ((MutableAction) getInstance()).arguments = element;
                attributes = new ActionArgumentListHandler(element, this);
            }
        }

        public void endElement(ELEMENT element) throws SAXException {
            if (AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT[element.ordinal()] == 1) {
                ((MutableAction) getInstance()).name = getCharacters();
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class ActionListHandler extends ServiceDescriptorHandler<List<MutableAction>> {
        public static final ELEMENT EL = ELEMENT.actionList;

        public ActionListHandler(List<MutableAction> list, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) list, serviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(ActionHandler.EL) != null) {
                element = new MutableAction();
                ((List) getInstance()).add(element);
                attributes = new ActionHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class AllowedValueListHandler extends ServiceDescriptorHandler<List<String>> {
        public static final ELEMENT EL = ELEMENT.allowedValueList;

        public AllowedValueListHandler(List<String> list, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) list, serviceDescriptorHandler);
        }

        public void endElement(ELEMENT element) throws SAXException {
            if (AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT[element.ordinal()] == 7) {
                ((List) getInstance()).add(getCharacters());
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class AllowedValueRangeHandler extends ServiceDescriptorHandler<MutableAllowedValueRange> {
        public static final ELEMENT EL = ELEMENT.allowedValueRange;

        public AllowedValueRangeHandler(MutableAllowedValueRange mutableAllowedValueRange, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) mutableAllowedValueRange, serviceDescriptorHandler);
        }

        public void endElement(org.fourthline.cling.binding.xml.Descriptor.Service.ELEMENT r2) throws org.xml.sax.SAXException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r0 = org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT;	 Catch:{ Exception -> 0x003e }
            r2 = r2.ordinal();	 Catch:{ Exception -> 0x003e }
            r2 = r0[r2];	 Catch:{ Exception -> 0x003e }
            switch(r2) {
                case 8: goto L_0x002e;
                case 9: goto L_0x001d;
                case 10: goto L_0x000c;
                default: goto L_0x000b;
            };	 Catch:{ Exception -> 0x003e }
        L_0x000b:
            goto L_0x003e;	 Catch:{ Exception -> 0x003e }
        L_0x000c:
            r2 = r1.getInstance();	 Catch:{ Exception -> 0x003e }
            r2 = (org.fourthline.cling.binding.staging.MutableAllowedValueRange) r2;	 Catch:{ Exception -> 0x003e }
            r0 = r1.getCharacters();	 Catch:{ Exception -> 0x003e }
            r0 = java.lang.Long.valueOf(r0);	 Catch:{ Exception -> 0x003e }
            r2.step = r0;	 Catch:{ Exception -> 0x003e }
            goto L_0x003e;	 Catch:{ Exception -> 0x003e }
        L_0x001d:
            r2 = r1.getInstance();	 Catch:{ Exception -> 0x003e }
            r2 = (org.fourthline.cling.binding.staging.MutableAllowedValueRange) r2;	 Catch:{ Exception -> 0x003e }
            r0 = r1.getCharacters();	 Catch:{ Exception -> 0x003e }
            r0 = java.lang.Long.valueOf(r0);	 Catch:{ Exception -> 0x003e }
            r2.maximum = r0;	 Catch:{ Exception -> 0x003e }
            goto L_0x003e;	 Catch:{ Exception -> 0x003e }
        L_0x002e:
            r2 = r1.getInstance();	 Catch:{ Exception -> 0x003e }
            r2 = (org.fourthline.cling.binding.staging.MutableAllowedValueRange) r2;	 Catch:{ Exception -> 0x003e }
            r0 = r1.getCharacters();	 Catch:{ Exception -> 0x003e }
            r0 = java.lang.Long.valueOf(r0);	 Catch:{ Exception -> 0x003e }
            r2.minimum = r0;	 Catch:{ Exception -> 0x003e }
        L_0x003e:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.binding.xml.UDA10ServiceDescriptorBinderSAXImpl.AllowedValueRangeHandler.endElement(org.fourthline.cling.binding.xml.Descriptor$Service$ELEMENT):void");
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class RootHandler extends ServiceDescriptorHandler<MutableService> {
        public RootHandler(MutableService mutableService, SAXParser sAXParser) {
            super((Object) mutableService, sAXParser);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(ActionListHandler.EL) != null) {
                attributes = new ArrayList();
                ((MutableService) getInstance()).actions = attributes;
                ActionListHandler actionListHandler = new ActionListHandler(attributes, this);
            }
            if (element.equals(StateVariableListHandler.EL) != null) {
                element = new ArrayList();
                ((MutableService) getInstance()).stateVariables = element;
                attributes = new StateVariableListHandler(element, this);
            }
        }
    }

    protected static class StateVariableHandler extends ServiceDescriptorHandler<MutableStateVariable> {
        public static final ELEMENT EL = ELEMENT.stateVariable;

        public StateVariableHandler(MutableStateVariable mutableStateVariable, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) mutableStateVariable, serviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(AllowedValueListHandler.EL) != null) {
                attributes = new ArrayList();
                ((MutableStateVariable) getInstance()).allowedValues = attributes;
                AllowedValueListHandler allowedValueListHandler = new AllowedValueListHandler(attributes, this);
            }
            if (element.equals(AllowedValueRangeHandler.EL) != null) {
                element = new MutableAllowedValueRange();
                ((MutableStateVariable) getInstance()).allowedValueRange = element;
                attributes = new AllowedValueRangeHandler(element, this);
            }
        }

        public void endElement(ELEMENT element) throws SAXException {
            element = AnonymousClass1.$SwitchMap$org$fourthline$cling$binding$xml$Descriptor$Service$ELEMENT[element.ordinal()];
            if (element == 1) {
                ((MutableStateVariable) getInstance()).name = getCharacters();
            } else if (element == 5) {
                element = getCharacters();
                Builtin byDescriptorName = Builtin.getByDescriptorName(element);
                ((MutableStateVariable) getInstance()).dataType = byDescriptorName != null ? byDescriptorName.getDatatype() : new CustomDatatype(element);
            } else if (element == 6) {
                ((MutableStateVariable) getInstance()).defaultValue = getCharacters();
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    protected static class StateVariableListHandler extends ServiceDescriptorHandler<List<MutableStateVariable>> {
        public static final ELEMENT EL = ELEMENT.serviceStateTable;

        public StateVariableListHandler(List<MutableStateVariable> list, ServiceDescriptorHandler serviceDescriptorHandler) {
            super((Object) list, serviceDescriptorHandler);
        }

        public void startElement(ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(StateVariableHandler.EL) != null) {
                element = new MutableStateVariable();
                attributes = attributes.getValue(ATTRIBUTE.sendEvents.toString());
                attributes = (attributes == null || attributes.toUpperCase(Locale.ROOT).equals("YES") == null) ? null : true;
                element.eventDetails = new StateVariableEventDetails(attributes);
                ((List) getInstance()).add(element);
                attributes = new StateVariableHandler(element, this);
            }
        }

        public boolean isLastElement(ELEMENT element) {
            return element.equals(EL);
        }
    }

    public <S extends Service> S describe(S s, String str) throws DescriptorBindingException, ValidationException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            log.fine("Reading service from XML descriptor");
            SAXParser sAXParser = new SAXParser();
            MutableService mutableService = new MutableService();
            hydrateBasic(mutableService, s);
            RootHandler rootHandler = new RootHandler(mutableService, sAXParser);
            sAXParser.parse(new InputSource(new StringReader(str.trim())));
            return mutableService.build(s.getDevice());
        } catch (S s2) {
            throw s2;
        } catch (S s22) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not parse service descriptor: ");
            stringBuilder.append(s22.toString());
            throw new DescriptorBindingException(stringBuilder.toString(), s22);
        }
    }
}
