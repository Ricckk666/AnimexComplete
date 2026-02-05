package it.itsrizzoli.animex_sb.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccProfileDto {

    private AccountDto account;

    private ProfileDto profile;
}
