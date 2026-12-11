package uk.gov.hmcts.reform.probate.model.forms.intestacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import uk.gov.hmcts.reform.probate.model.YesNo;
import uk.gov.hmcts.reform.probate.model.forms.Address;
import uk.gov.hmcts.reform.probate.model.forms.AliasOtherNames;
import uk.gov.hmcts.reform.probate.model.forms.ProbateDeceased;
import uk.gov.hmcts.reform.probate.model.jackson.InvertOptionYesNoDeserializer;
import uk.gov.hmcts.reform.probate.model.jackson.InvertOptionYesNoSerializer;
import uk.gov.hmcts.reform.probate.model.jackson.OptionYesNoDeserializer;
import uk.gov.hmcts.reform.probate.model.jackson.OptionYesNoSerializer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class IntestacyDeceased extends ProbateDeceased {
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    private Boolean domiciledInEnglandOrWales;

    @Schema(description = "Does the deceased have other children?",
        allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anyOtherChildren")
    private Boolean otherChildren;

    @Schema(description = "Are all the deceased's children over 18?",
        allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("allChildrenOver18")
    private Boolean allDeceasedChildrenOverEighteen;

    @Deprecated
    @Schema(description = "Did any of the deceased's children die before the deceased?",
        allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anyDeceasedChildren")
    private Boolean anyDeceasedChildrenDieBeforeDeceased;

    @JsonProperty("anyPredeceasedChildren")
    private String childrenDiedBeforeDeceased;

    @Schema(description = "Did any of these children have surviving children?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anySurvivingGrandchildren")
    private Boolean grandChildrenSurvived;

    @Schema(
            description = "Was your parent (deceased's child) alive at the time of deceased's death?"
                   + " The value stored in ccd is inverted to the value used in the frontend"
                   + " (ccd stores was your parent dead)",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = InvertOptionYesNoDeserializer.class)
    @JsonSerialize(using = InvertOptionYesNoSerializer.class)
    @JsonProperty("childAlive")
    private Boolean childAlive;

    @Schema(description = "Are any of the deceased children under 18?",
        allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anyGrandchildrenUnder18")
    private Boolean anyDeceasedGrandchildrenUnderEighteen;

    @Schema(description = "Does the deceased have any children?",
        allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    private Boolean anyChildren;

    @Schema(description = "Does the grandchild parent have other children?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("grandchildParentHasOtherChildren")
    private Boolean grandchildParentOtherChildren;

    @Schema(description = "Does the grandchild parent children are over 18?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("grandchildParentHasAllChildrenOver18")
    private Boolean grandchildParentChildrenOverEighteen;

    @Schema(description = "Did the deceased have any living descendants?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anyLivingDescendants")
    private Boolean anyLivingDescendants;

    @Schema(description = "Is the deceased’s other parent alive?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    @JsonProperty("anyOtherParentAlive")
    private Boolean anyOtherParentAlive;

    @Schema(description = "Does the deceased have any living parents at time of death?",
            allowableValues = {YesNo.Constants.YES_VALUE, YesNo.Constants.NO_VALUE})
    @JsonDeserialize(using = OptionYesNoDeserializer.class)
    @JsonSerialize(using = OptionYesNoSerializer.class)
    private Boolean anyLivingParents;

    @Builder
    public IntestacyDeceased(String firstName, String lastName, Boolean nameAsOnTheWill, String aliasFirstNameOnWill,
                             String aliasLastNameOnWill, Boolean alias, Map<String, AliasOtherNames> otherNames,
                             Boolean married, Boolean marriedYN, String deceasedSpouseName, Address address,
                             String postcode, String postcodeAddress,
                             Boolean addressFound, List<Map<String, Object>> addresses, LocalDateTime dateOfBirth,
                             LocalDateTime dateOfDeath, String domicile, String maritalStatus, Boolean diedEngOrWales,
                             String deathCertificate, Boolean domiciledInEnglandOrWales,
                             Boolean divorcedInEnglandOrWales, Boolean divorcedDateKnown, LocalDate divorcedDate,
                             Boolean otherChildren, Boolean allDeceasedChildrenOverEighteen,
                             Boolean anyDeceasedChildrenDieBeforeDeceased, String childrenDiedBeforeDeceased,
                             Boolean grandChildrenSurvived, Boolean childAlive, Boolean englishForeignDeathCert,
                             Boolean foreignDeathCertTranslation, Boolean anyDeceasedGrandchildrenUnderEighteen,
                             Boolean anyChildren, Boolean grandchildParentOtherChildren,
                             Boolean grandchildParentChildrenOverEighteen, Boolean anyLivingDescendants,
                             Boolean anyOtherParentAlive, Boolean anyLivingParents) {

        super(firstName, lastName, nameAsOnTheWill, aliasFirstNameOnWill, aliasLastNameOnWill, alias, otherNames,
                married, marriedYN, deceasedSpouseName, address, postcode, postcodeAddress, addressFound,
            addresses, dateOfBirth, dateOfDeath, domicile, diedEngOrWales, deathCertificate,
                englishForeignDeathCert, foreignDeathCertTranslation, maritalStatus, divorcedInEnglandOrWales,
                divorcedDateKnown, divorcedDate);
        this.domiciledInEnglandOrWales = domiciledInEnglandOrWales;
        this.otherChildren = otherChildren;
        this.allDeceasedChildrenOverEighteen = allDeceasedChildrenOverEighteen;
        this.anyDeceasedChildrenDieBeforeDeceased = anyDeceasedChildrenDieBeforeDeceased;
        this.childrenDiedBeforeDeceased = childrenDiedBeforeDeceased;
        this.grandChildrenSurvived = grandChildrenSurvived;
        this.childAlive = childAlive;
        this.anyDeceasedGrandchildrenUnderEighteen = anyDeceasedGrandchildrenUnderEighteen;
        this.anyChildren = anyChildren;
        this.grandchildParentOtherChildren = grandchildParentOtherChildren;
        this.grandchildParentChildrenOverEighteen = grandchildParentChildrenOverEighteen;
        this.anyLivingDescendants = anyLivingDescendants;
        this.anyOtherParentAlive = anyOtherParentAlive;
        this.anyLivingParents = anyLivingParents;
    }
}
