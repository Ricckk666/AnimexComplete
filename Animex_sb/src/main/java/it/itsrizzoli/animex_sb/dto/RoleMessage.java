package it.itsrizzoli.animex_sb.dto;

import it.itsrizzoli.animex_sb.entity.RoleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleMessage {

    private RoleType role;
    private Instant timeStamp;
}
