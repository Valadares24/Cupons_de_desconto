@RestController
@RequestMapping("/coupons")
public class CupomController {

    @Autowired
    private CupomService service;

    @PostMapping
    public ResponseEntity<Cupom> create(@RequestBody CupomRequestDTO dto) {
        // Converter DTO para Entity e chamar service.criar
        return ResponseEntity.status(HttpStatus.CREATED).body(null); 
    }

    @PostMapping("/apply")
    public ResponseEntity<ApplyResponseDTO> apply(@RequestBody ApplyRequestDTO dto) {
        return ResponseEntity.ok(service.aplicar(dto.code(), dto.cartValue()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        // Regra: Só deleta se usedCount == 0
        return ResponseEntity.noContent().build();
    }

    
}